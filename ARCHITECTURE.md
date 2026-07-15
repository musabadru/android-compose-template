# 📐 Modules Graph

```mermaid
%%{
    init: {
      "theme": "base",
      "themeVariables": {
        "mainBkg": "#121418",
        "primaryColor": "#1b3a1b",
        "primaryTextColor": "#e0e3de",
        "primaryBorderColor": "#76c893",
        "nodeBorder": "#76c893",
        "lineColor": "#76c893",
        "secondaryColor": "#1f2721",
        "tertiaryColor": "#232c26",
        "clusterBkg": "#182018",
        "clusterBorder": "#4caf50",
        "nodeTextColor": "#e0e3de",
        "edgeLabelBackground": "#111316",
        "edgeLabelColor": "#cfe9de",
        "fontSize": "28px",
        "fontFamily": "JetBrains Mono, Inter, system-ui"
      }
    }
}%%

graph LR
    subgraph :core
        :core:data("data")
        :core:ui("ui")
        :core:domain("domain")
        :core:resources("resources")
        :core:settings("settings")
        :core:di("di")
        :core:crash("crash")
        :core:utils("utils")
    end
    subgraph :lib
        :lib:dynamic-theme("dynamic-theme")
        :lib:colors("colors")
        :lib:image("image")
        :lib:gesture("gesture")
        :lib:modalsheet("modalsheet")
        :lib:zoomable("zoomable")
        :lib:snowfall("snowfall")
    end
    subgraph :feature
        :feature:root("root")
        :feature:main("main")
        :feature:settings("settings")
        :feature:help("help")
        :feature:easter-egg("easter-egg")
        :feature:media-picker("media-picker")
    end

    :app --> :feature:root
    :app --> :feature:media-picker
    :app --> :core:data
    :app --> :core:ui
    :app --> :core:domain
    :app --> :core:resources
    :app --> :core:settings
    :app --> :core:di
    :app --> :core:crash
    :app --> :core:utils

    :benchmark --> :app

    :feature:root --> :feature:main
    :feature:root --> :feature:settings
    :feature:root --> :feature:help
    :feature:root --> :feature:easter-egg
    :feature:main --> :feature:settings

    :feature:root --> :core:data
    :feature:root --> :core:ui
    :feature:root --> :core:domain
    :feature:root --> :core:resources
    :feature:root --> :core:settings
    :feature:root --> :core:di
    :feature:root --> :core:crash
    :feature:main --> :core:data
    :feature:main --> :core:ui
    :feature:main --> :core:domain
    :feature:main --> :core:resources
    :feature:main --> :core:settings
    :feature:main --> :core:di
    :feature:main --> :core:crash
    :feature:settings --> :core:data
    :feature:settings --> :core:ui
    :feature:settings --> :core:domain
    :feature:settings --> :core:resources
    :feature:settings --> :core:settings
    :feature:settings --> :core:di
    :feature:settings --> :core:crash
    :feature:help --> :core:data
    :feature:help --> :core:ui
    :feature:help --> :core:domain
    :feature:help --> :core:resources
    :feature:help --> :core:settings
    :feature:help --> :core:di
    :feature:help --> :core:crash
    :feature:easter-egg --> :core:data
    :feature:easter-egg --> :core:ui
    :feature:easter-egg --> :core:domain
    :feature:easter-egg --> :core:resources
    :feature:easter-egg --> :core:settings
    :feature:easter-egg --> :core:di
    :feature:easter-egg --> :core:crash
    :feature:media-picker --> :core:data
    :feature:media-picker --> :core:ui
    :feature:media-picker --> :core:domain
    :feature:media-picker --> :core:resources
    :feature:media-picker --> :core:settings
    :feature:media-picker --> :core:di
    :feature:media-picker --> :core:crash

    :core:data --> :core:di
    :core:data --> :core:domain
    :core:data --> :core:resources
    :core:data --> :core:settings
    :core:data --> :core:utils
    :core:ui --> :core:di
    :core:ui --> :core:domain
    :core:ui --> :core:resources
    :core:ui --> :core:settings
    :core:ui --> :core:utils
    :core:settings --> :core:di
    :core:settings --> :core:domain
    :core:settings --> :core:resources
    :core:utils --> :core:domain
    :core:utils --> :core:resources
    :core:utils --> :core:settings
    :core:domain --> :core:resources
    :core:crash --> :core:ui
    :core:crash --> :core:settings

    :core:ui --> :lib:dynamic-theme
    :core:ui --> :lib:colors
    :core:ui --> :lib:image
    :core:ui --> :lib:gesture
    :core:ui --> :lib:modalsheet
    :core:ui --> :lib:zoomable
    :core:ui --> :lib:snowfall
    :core:settings --> :lib:dynamic-theme

    :lib:colors --> :lib:gesture
    :lib:colors --> :lib:image
    :lib:colors --> :lib:zoomable
    :lib:image --> :lib:gesture
```
