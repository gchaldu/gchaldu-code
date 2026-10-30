package dev.gabriel.agent.core.port;

import dev.gabriel.agent.core.model.LlmRequest;
import dev.gabriel.agent.core.model.LlmResponse;

public interface LlmClient {

    LlmResponse send(LlmRequest request);
}