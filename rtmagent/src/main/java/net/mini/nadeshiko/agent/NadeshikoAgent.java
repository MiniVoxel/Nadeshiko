package net.mini.nadeshiko.agent;

import java.lang.instrument.Instrumentation;

public class NadeshikoAgent {
    private static Instrumentation inst;

    public static void init(Instrumentation instrumentation) {
        inst = instrumentation;
    }

    public static boolean isLoaded() {
        return inst != null;
    }

    public static Instrumentation getInstrumentation() {
        return inst;
    }
}