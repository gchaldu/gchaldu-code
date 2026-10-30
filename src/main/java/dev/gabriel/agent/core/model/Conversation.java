package dev.gabriel.agent.core.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Conversation {

    private final List<Message> messages = new ArrayList<>();

    public void add(Message message) {
        Objects.requireNonNull(message, "message no puede ser null");
        messages.add(message);
    }

    public List<Message> messages() {
        return List.copyOf(messages);
    }
}