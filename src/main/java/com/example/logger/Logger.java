package com.example.logger;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public final class Logger {
    private static volatile Logger instance;
    private int counter = 0;
    private final DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm:ss");

    private Logger() {}

    public static Logger getInstance() {
        Logger ref = instance;
        if (ref == null) {
            synchronized (Logger.class) {
                ref = instance;
                if (ref == null) instance = ref = new Logger();
            }
        }
        return ref;
    }

    public void log(String msg) {
        String ts = LocalDateTime.now().format(fmt);
        System.out.println("[" + ts + " " + (++counter) + "] " + msg);
    }
}
