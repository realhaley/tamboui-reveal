package dev.tamboui.reveal.tui;

import dev.tamboui.reveal.core.Direction;

/**
 * Placeholder transition adapter.
 * TODO: wire real TFX transition execution against TamboUI render surface.
 */
public class TransitionEngine {
    public String describe(TransitionStyle style, Direction direction) {
        if (style == TransitionStyle.NONE) {
            return "none";
        }
        return style.name().toLowerCase() + "(" + direction.name().toLowerCase() + ")";
    }
}
