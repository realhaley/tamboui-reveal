package dev.tamboui.reveal.cli;

import java.nio.file.Files;
import java.nio.file.Path;

import dev.tamboui.reveal.tui.RevealPresenter;
import dev.tamboui.reveal.tui.TransitionStyle;

public class Main {
    public static void main(String[] args) throws Exception {
        if (args.length < 2 || !"present".equals(args[0])) {
            System.out.println("Usage: tamboui-reveal present <deck.md> [transition] [--snapshot] [--export-dir <dir>]");
            System.out.println("Transitions: NONE, FADE, SLIDE_LEFT, SLIDE_RIGHT");
            return;
        }
        Path file = Path.of(args[1]);
        if (!Files.exists(file)) {
            Path fallback = Path.of("..").resolve(args[1]).normalize();
            if (Files.exists(fallback)) {
                file = fallback;
            }
        }

        TransitionStyle style = args.length >= 3 && !args[2].startsWith("--")
                ? TransitionStyle.valueOf(args[2].toUpperCase())
                : TransitionStyle.FADE;

        boolean snapshot = false;
        Path exportDir = null;
        for (int i = 2; i < args.length; i++) {
            if ("--snapshot".equals(args[i])) {
                snapshot = true;
            }
            if ("--export-dir".equals(args[i]) && i + 1 < args.length) {
                exportDir = Path.of(args[++i]);
            }
        }

        new RevealPresenter().present(file, style, exportDir, snapshot);
    }
}
