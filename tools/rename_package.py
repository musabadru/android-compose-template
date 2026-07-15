#!/usr/bin/env python3
"""
Rename the base Kotlin/Java package throughout this repository.

Usage:
    python tools/rename_package.py --new com.example.myapp [--old com.t8rin.imagetoolbox] [--dry-run]

What it does, run from the repository root (must be a git working tree):

  1. Moves every directory tree whose path ends exactly with the old
     package's path (e.g. `.../src/main/kotlin/com/t8rin/imagetoolbox`)
     to the equivalent new package path, via `git mv`, so file history is
     preserved. Only the shallowest matching directory per source root is
     moved (its subdirectories move along with it).
  2. Rewrites every git-tracked text file (.kt, .kts, .java, .xml, .pro,
     .properties, .conf, .gradle, .toml, .md, .txt), replacing the dotted
     old package string with the new one wherever it appears - package
     declarations, imports, `android.namespace`/`applicationId`-derived
     resValue strings, ProGuard/R8 keep rules, detekt/compose-compiler
     config, etc.

Safe to re-run: if `--old` is not present anywhere, it's a no-op. Use
--dry-run first to preview every directory move and file rewrite count
before committing to it. This does not touch `applicationId` itself
(app/build.gradle.kts) or run a build - do that afterward.
"""
import argparse
import subprocess
import sys
from pathlib import Path

TEXT_EXTENSIONS = {
    ".kt", ".kts", ".java", ".xml", ".pro", ".properties", ".conf",
    ".md", ".toml", ".txt", ".gradle",
}


def git_ls_files(root: Path) -> list[str]:
    out = subprocess.run(
        ["git", "ls-files"], cwd=root, capture_output=True, text=True, check=True
    )
    return [line for line in out.stdout.splitlines() if line.strip()]


def tracked_dirs(rel_files: list[str]) -> set[str]:
    """All directories (posix-style relative paths) that contain at least
    one tracked file, including every ancestor directory."""
    dirs: set[str] = set()
    for f in rel_files:
        parts = f.split("/")[:-1]
        for i in range(1, len(parts) + 1):
            dirs.add("/".join(parts[:i]))
    return dirs


def find_package_dirs(dirs: set[str], old_segments: list[str]) -> list[str]:
    """Directories whose path ends exactly with old_segments, keeping only
    the shallowest match per branch (its own subtree covers deeper ones)."""
    n = len(old_segments)
    matches = []
    for d in dirs:
        parts = d.split("/")
        if len(parts) >= n and parts[-n:] == old_segments:
            matches.append(d)
    matches.sort(key=lambda p: len(p.split("/")))
    shallow: list[str] = []
    for m in matches:
        if not any(m == s or m.startswith(s + "/") for s in shallow):
            shallow.append(m)
    return shallow


def move_dirs(root: Path, old_segments: list[str], new_segments: list[str], dry_run: bool) -> None:
    rel_files = git_ls_files(root)
    dirs = tracked_dirs(rel_files)
    matches = find_package_dirs(dirs, old_segments)

    if not matches:
        print(f"No directories found matching path '{'/'.join(old_segments)}'.")
        return

    for old_rel in matches:
        parts = old_rel.split("/")
        new_rel = "/".join(parts[: -len(old_segments)] + new_segments)
        print(f"{'[dry-run] ' if dry_run else ''}git mv {old_rel} -> {new_rel}")
        if not dry_run:
            (root / new_rel).parent.mkdir(parents=True, exist_ok=True)
            subprocess.run(["git", "mv", old_rel, new_rel], cwd=root, check=True)


def rewrite_text(root: Path, old_pkg: str, new_pkg: str, dry_run: bool) -> None:
    old_path = old_pkg.replace(".", "/")
    new_path = new_pkg.replace(".", "/")
    changed = 0
    # Re-list files: directory moves above already updated the git index.
    for rel in git_ls_files(root):
        p = root / rel
        if p.suffix.lower() not in TEXT_EXTENSIONS:
            continue
        try:
            content = p.read_text(encoding="utf-8")
        except (UnicodeDecodeError, FileNotFoundError):
            continue
        if old_pkg not in content and old_path not in content:
            continue
        changed += 1
        if dry_run:
            print(f"[dry-run] would rewrite {rel}")
        else:
            new_content = content.replace(old_pkg, new_pkg).replace(old_path, new_path)
            p.write_text(new_content, encoding="utf-8")

    print(f"{'[dry-run] would rewrite' if dry_run else 'rewrote'} {changed} files containing '{old_pkg}' or '{old_path}'")


def main() -> None:
    ap = argparse.ArgumentParser(
        description=__doc__, formatter_class=argparse.RawDescriptionHelpFormatter
    )
    ap.add_argument("--new", required=True, help="New base package, e.g. com.example.myapp")
    ap.add_argument("--old", default="com.t8rin.imagetoolbox", help="Old base package to replace")
    ap.add_argument("--root", default=".", help="Repository root (default: current directory)")
    ap.add_argument("--dry-run", action="store_true", help="Preview changes without writing anything")
    args = ap.parse_args()

    root = Path(args.root).resolve()
    if not (root / ".git").exists():
        sys.exit(f"error: {root} does not look like a git repository root")

    if args.old == args.new:
        print("Old and new package are identical, nothing to do.")
        return

    old_segments = args.old.split(".")
    new_segments = args.new.split(".")

    print(f"Renaming package '{args.old}' -> '{args.new}' in {root}")
    move_dirs(root, old_segments, new_segments, args.dry_run)
    rewrite_text(root, args.old, args.new, args.dry_run)
    print("Dry run complete, no changes written." if args.dry_run else "Done.")


if __name__ == "__main__":
    main()
