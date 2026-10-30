package dev.gabriel.agent.core.model;

import java.util.List;
import java.util.Objects;

public record Message(Role role, List<ContentBlock> content) {

    public Message {
        Objects.requireNonNull(role, "role no puede ser null");
        Objects.requireNonNull(content, "content no puede ser null");
        content = List.copyOf(content);
    }

    public static Message user(String text) {
        return new Message(Role.USER, List.of(new TextBlock(text)));
    }

    public static Message assistant(String text) {
        return new Message(Role.ASSISTANT, List.of(new TextBlock(text)));
    }

    public String text() {
        StringBuilder sb = new StringBuilder();
        for (ContentBlock block : content) {
            switch (block) {
                case TextBlock t -> sb.append(t.text());
            }
        }
        return sb.toString();
    }
}