package dev.tamboui.reveal.widget;

import dev.tamboui.reveal.markdown.Slide;

/**
 * Placeholder renderer.
 * Next step: map CommonMark AST nodes to actual TamboUI widgets.
 */
public class MarkdownWidgetRenderer {
    public String renderToText(Slide slide) {
        return slide == null ? "" : slide.rawMarkdown();
    }
}
