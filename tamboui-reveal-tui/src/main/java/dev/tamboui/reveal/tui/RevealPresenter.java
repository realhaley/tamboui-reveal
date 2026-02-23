package dev.tamboui.reveal.tui;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import dev.tamboui.reveal.core.Direction;
import dev.tamboui.reveal.core.RevealSession;
import dev.tamboui.reveal.markdown.CommonmarkSlideParser;
import dev.tamboui.reveal.markdown.SlideDeck;

/**
 * Temporary text presenter; next step is real TamboUI + TFX runtime.
 */
public class RevealPresenter {

    public void present(Path markdownFile, TransitionStyle transition) throws IOException {
        String content = Files.readString(markdownFile);
        SlideDeck deck = new CommonmarkSlideParser().parse(content);
        RevealSession session = new RevealSession(deck);
        TransitionEngine transitions = new TransitionEngine();

        System.out.println("tamboui-reveal");
        System.out.println("deck: " + markdownFile);
        System.out.println("slides(total): " + session.totalSlides());
        System.out.println("sections(horizontal): " + deck.horizontalSize());
        System.out.println("transition: " + transition);
        System.out.println("current position: h=" + session.position().h() + ", v=" + session.position().v());
        System.out.println("current title line: " + firstLine(session.currentSlide().rawMarkdown()));

        // quick navigation demo (Reveal-style axes)
        move(session, Direction.DOWN, transitions, transition);
        move(session, Direction.RIGHT, transitions, transition);
        move(session, Direction.UP, transitions, transition);
        move(session, Direction.LEFT, transitions, transition);

        System.out.println("\nTODO: wire real TamboUI widgets + TFX runtime loop with arrow key handling.");
    }

    private static void move(RevealSession session, Direction direction, TransitionEngine transitions, TransitionStyle style) {
        boolean moved = session.move(direction);
        System.out.println("move " + direction + " -> " + (moved ? "ok" : "blocked")
                + ", transition=" + transitions.describe(style, direction)
                + ", now h=" + session.position().h() + ", v=" + session.position().v());
    }

    private static String firstLine(String markdown) {
        String[] lines = markdown.split("\\R", 2);
        return lines.length == 0 ? "" : lines[0];
    }
}
