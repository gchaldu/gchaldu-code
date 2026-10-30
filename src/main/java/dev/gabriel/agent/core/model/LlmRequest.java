package dev.gabriel.agent.core.model;

import java.util.List;
import java.util.Objects;

public record LlmRequest(List<Message> messages) {

    public LlmRequest {
        Objects.requireNonNull(messages, "messages no puede ser null");
        if (messages.isEmpty()) {
            throw new IllegalArgumentException("Un pedido necesita al menos un mensaje");
        }
        messages = List.copyOf(messages);
    }
}