package dev.tamboui.reveal.cli;

import java.nio.file.Path;

import dev.tamboui.reveal.tui.RevealPresenter;
import dev.tamboui.reveal.tui.TransitionStyle;

public class Main {
    public static void main(String[] args) throws Exception {
        if (args.length < 2 || !"present".equals(args[0])) {
            System.out.println("Usage: tamboui-reveal present <deck.md> [transition]");
            System.out.println("Transitions: NONE, FADE, SLIDE_LEFT, SLIDE_RIGHT");
            return;
        }
        Path file = Path.of(args[1]);
        if (!java.nio.file.Files.exists(file)) {
            Path fallback = Path.of("..").resolve(args[1]).normalize();
            if (java.nio.file.Files.exists(fallback)) {
                file = fallback;
            }
        }
        TransitionStyle style = args.length >= 3 ? TransitionStyle.valueOf(args[2].toUpperCase()) : TransitionStyle.FADE;
        new RevealPresenter().present(file, style);
    }
}
