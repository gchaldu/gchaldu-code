package dev.gabriel.agent.core.model;

import java.util.Objects;

public record LlmResponse(Message message, StopReason stopReason) {

    public LlmResponse {
        Objects.requireNonNull(message, "message no puede ser null");
        Objects.requireNonNull(stopReason, "stopReason no puede ser null");
        if (message.role() != Role.ASSISTANT) {
            throw new IllegalArgumentException("La respuesta del modelo tiene que tener rol ASSISTANT");
        }
    }
}