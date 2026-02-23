package dev.tamboui.reveal.tui;

import java.time.Duration;
import java.util.Arrays;

import dev.tamboui.reveal.core.Direction;
import dev.tamboui.reveal.core.RevealSession;
import dev.tamboui.style.Color;
import dev.tamboui.toolkit.app.ToolkitRunner;
import dev.tamboui.toolkit.element.Element;
import dev.tamboui.toolkit.event.EventResult;
import dev.tamboui.tui.TuiConfig;

import static dev.tamboui.toolkit.Toolkit.*;

public class RevealTuiApp {
    private final RevealSession session;
    private final TransitionStyle transitionStyle;
    private final TransitionEngine transitionEngine = new TransitionEngine();
    private String lastTransition = "none";
    private ToolkitRunner runner;

    public RevealTuiApp(RevealSession session, TransitionStyle transitionStyle) {
        this.session = session;
        this.transitionStyle = transitionStyle;
    }

    public void run() throws Exception {
        var config = TuiConfig.builder()
                .tickRate(Duration.ofMillis(60))
                .build();

        try (var localRunner = ToolkitRunner.create(config)) {
            this.runner = localRunner;
            localRunner.run(this::renderUI);
        }
    }

    private Element renderUI() {
        var pos = session.position();
        String[] lines = session.currentSlide().rawMarkdown().split("\\R");

        return column(
                panel(() -> row(
                        text(" tamboui-reveal ").bold().black().bg(Color.CYAN),
                        text("  h:").dim(), text(String.valueOf(pos.h())).bold(),
                        text(" v:").dim(), text(String.valueOf(pos.v())).bold(),
                        text("  transition:").dim(), text(lastTransition).yellow(),
                        text("  [←/→/↑/↓] navigate  [q] quit").dim()
                ).spacing(1).length(1))
                        .rounded()
                        .borderColor(Color.DARK_GRAY)
                        .length(3),

                panel(() -> column(Arrays.stream(lines)
                                .map(l -> text(l.isBlank() ? " " : l))
                                .toArray(Element[]::new))
                        .onKeyEvent(event -> {
                            if (event.isQuit() || event.isChar('q') || event.isChar('Q')) {
                                if (runner != null) {
                                    runner.quit();
                                }
                                return EventResult.HANDLED;
                            }
                            if (event.isRight()) {
                                return onMove(Direction.RIGHT);
                            }
                            if (event.isLeft()) {
                                return onMove(Direction.LEFT);
                            }
                            if (event.isDown()) {
                                return onMove(Direction.DOWN);
                            }
                            if (event.isUp()) {
                                return onMove(Direction.UP);
                            }
                            return EventResult.UNHANDLED;
                        }))
                        .title("Slide")
                        .rounded()
                        .fill()
        );
    }

    private EventResult onMove(Direction dir) {
        boolean moved = session.move(dir);
        if (moved) {
            lastTransition = transitionEngine.describe(transitionStyle, dir);
            return EventResult.HANDLED;
        }
        return EventResult.UNHANDLED;
    }
}
