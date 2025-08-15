package com.example;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public final class Logger {
    private static volatile Logger instance;
    private int counter = 0;
    private final DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm:ss");

    private Logger() {
    }

    public static Logger getInstance() {
        Logger local = instance;
        if (local == null) {
            synchronized (Logger.class) {
                local = instance;
                if (local == null) {
                    instance = local = new Logger();
                }
            }
        }
        return local;
    }

    public void log(String msg) {
        String ts = LocalDateTime.now().format(fmt);
        System.out.println("[" + ts + " " + (++counter) + "] " + msg);
    }
}
