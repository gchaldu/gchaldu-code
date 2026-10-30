package dev.gabriel.agent.cli;

import java.util.concurrent.Callable;

import picocli.CommandLine;
import picocli.CommandLine.Command;
import picocli.CommandLine.Parameters;

@Command(
        name = "agent",
        mixinStandardHelpOptions = true,
        versionProvider = ManifestVersionProvider.class,
        description = "Agente de programación en la terminal.")
public class AgentCli implements Callable<Integer> {

    @Parameters(
            arity = "0..1",
            paramLabel = "PROMPT",
            description = "Pedido para el agente. Sin argumento abrirá el modo interactivo (etapa 7).")
    private String prompt;

    @Override
    public Integer call() {
        if (prompt == null) {
            System.out.println("Todavía no hay modo interactivo. Probá: agent \"hola\"");
            return 0;
        }
        System.out.println("Recibí: " + prompt);
        return 0;
    }

    public static void main(String[] args) {
        int exitCode = new CommandLine(new AgentCli()).execute(args);
        System.exit(exitCode);
    }
}