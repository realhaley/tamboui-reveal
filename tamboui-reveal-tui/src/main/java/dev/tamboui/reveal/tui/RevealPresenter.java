package dev.tamboui.reveal.tui;

import java.nio.file.Files;
import java.nio.file.Path;

import dev.tamboui.reveal.core.RevealSession;
import dev.tamboui.reveal.markdown.CommonmarkSlideParser;
import dev.tamboui.reveal.markdown.SlideDeck;

/**
 * Temporary text presenter; next step is real TamboUI + TFX runtime.
 */
public class RevealPresenter {

    public void present(Path markdownFile, TransitionStyle transition, Path exportDir, boolean snapshotMode) throws Exception {
        String content = Files.readString(markdownFile);
        SlideDeck deck = new CommonmarkSlideParser().parse(content);
        RevealSession session = new RevealSession(deck);
        new RevealTuiApp(session, transition, exportDir, snapshotMode).run();
    }
}
