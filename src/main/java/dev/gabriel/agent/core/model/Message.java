package dev.gabriel.agent.core.model;

import java.util.Objects;

public record Message(Role role, String text) {

    public Message {
        Objects.requireNonNull(role, "role no puede ser null");
        Objects.requireNonNull(text, "text no puede ser null");
    }

    public static Message user(String text) {
        return new Message(Role.USER, text);
    }

    public static Message assistant(String text) {
        return new Message(Role.ASSISTANT, text);
    }
}