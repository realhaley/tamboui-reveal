# tamboui-reveal

Reveal-style Markdown presentations in the terminal using TamboUI + TFX transitions.

## Modules

- `markdown-core` — CommonMark parsing + slide segmentation
- `markdown-widget` — CommonMark AST -> TamboUI widgets (initial stub)
- `tamboui-reveal-core` — deck model + navigation state
- `tamboui-reveal-tui` — TUI runtime + transitions
- `tamboui-reveal-cli` — command-line launcher

## Run (MVP)

```bash
./gradlew :tamboui-reveal-cli:run --args="present docs/demo.md FADE"
```

Current MVP supports Reveal-style delimiters:

- `---` horizontal slides (left/right)
- `--` vertical sub-slides (up/down)
