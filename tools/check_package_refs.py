#!/usr/bin/env python3
"""
Report every remaining reference to a package string across the repository.

Usage:
    python tools/check_package_refs.py [--old com.t8rin.imagetoolbox]

Run this after tools/rename_package.py to confirm nothing was missed, or
at any time to audit for leftover references to the original package
(e.g. after a partial manual rename). Exits non-zero if any references
are found so it can be used as a CI guard.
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


def main() -> None:
    ap = argparse.ArgumentParser(
        description=__doc__, formatter_class=argparse.RawDescriptionHelpFormatter
    )
    ap.add_argument("--old", default="com.t8rin.imagetoolbox", help="Package string to search for")
    ap.add_argument("--root", default=".", help="Repository root (default: current directory)")
    args = ap.parse_args()

    root = Path(args.root).resolve()
    old_path = args.old.replace(".", "/")

    hits: list[tuple[str, list[int]]] = []
    path_hits: list[str] = []

    for rel in git_ls_files(root):
        p = root / rel
        if old_path in rel.split("/")[:-1] or rel.endswith("/" + old_path):
            path_hits.append(rel)
        if p.suffix.lower() not in TEXT_EXTENSIONS:
            continue
        try:
            lines = p.read_text(encoding="utf-8").splitlines()
        except (UnicodeDecodeError, FileNotFoundError):
            continue
        line_nums = [
            i + 1 for i, line in enumerate(lines)
            if args.old in line or old_path in line
        ]
        if line_nums:
            hits.append((rel, line_nums))

    if path_hits:
        print(f"=== {len(path_hits)} directory path(s) still containing '{old_path}' ===")
        for p in path_hits:
            print(f"  {p}")
        print()

    if hits:
        print(f"=== {len(hits)} file(s) still containing '{args.old}' ===")
        for rel, line_nums in hits:
            preview = ", ".join(str(n) for n in line_nums[:5])
            more = f" (+{len(line_nums) - 5} more)" if len(line_nums) > 5 else ""
            print(f"  {rel}: lines {preview}{more}")

    if not hits and not path_hits:
        print(f"Clean — no references to '{args.old}' found.")
        sys.exit(0)
    sys.exit(1)


if __name__ == "__main__":
    main()
