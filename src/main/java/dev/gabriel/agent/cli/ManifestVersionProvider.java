package dev.gabriel.agent.cli;

import picocli.CommandLine.IVersionProvider;

public class ManifestVersionProvider implements IVersionProvider {

    @Override
    public String[] getVersion() {
        String version = AgentCli.class.getPackage().getImplementationVersion();
        return new String[] { "agent " + (version != null ? version : "dev") };
    }
}