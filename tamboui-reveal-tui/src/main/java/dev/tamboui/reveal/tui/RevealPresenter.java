package dev.tamboui.reveal.tui;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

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

        System.out.println("tamboui-reveal");
        System.out.println("deck: " + markdownFile);
        System.out.println("slides: " + session.totalSlides());
        System.out.println("transition: " + transition);
        System.out.println("\nTODO: wire real TamboUI widgets + TFX transitions.");
    }
}
