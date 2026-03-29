package net.mini.nadeshiko.agent;

import java.lang.instrument.Instrumentation;

public class AgentMain {

    public static void premain(String args, Instrumentation inst) {
        System.out.println("Nadeshiko RTMAgent loaded with Java " + System.getProperty("java.version"));
        NadeshikoAgent.init(inst);
    }

    public static void agentmain(String args, Instrumentation inst) {
        System.out.println("Nadeshiko RTMAgent loaded with Java " + System.getProperty("java.version"));
        NadeshikoAgent.init(inst);
    }
}