package dev.gabriel.agent.core.model;

import java.util.Objects;

public record TextBlock(String text) implements ContentBlock {

    public TextBlock {
        Objects.requireNonNull(text, "text no puede ser null");
    }
}