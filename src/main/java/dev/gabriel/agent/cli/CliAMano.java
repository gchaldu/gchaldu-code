package dev.gabriel.agent.cli;

import java.io.PrintStream;

public class CliAMano {

    public static void main(String[] args) {
        int exitCode = run(args);
        System.exit(exitCode);
    }

    static int run(String[] args) {
        if (args.length == 0) {
            System.out.println("Todavía no hay modo interactivo. Probá: agent \"hola\"");
            return 0;
        }
        if (args.length > 1) {
            System.err.println("Sobran argumentos: se esperaba uno solo.");
            printHelp(System.err);
            return 2;
        }
        String arg = args[0];
        if (arg.equals("--help") || arg.equals("-h")) {
            printHelp(System.out);
            return 0;
        }
        if (arg.startsWith("-")) {
            System.err.println("Opción desconocida: " + arg);
            printHelp(System.err);
            return 2;
        }
        System.out.println("Recibí: " + arg);
        return 0;
    }

    static void printHelp(PrintStream out) {
        out.println("Uso: agent [-h] [PROMPT]");
        out.println("Agente de programación en la terminal.");
    }
}