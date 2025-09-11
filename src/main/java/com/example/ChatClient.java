package com.example;

import java.io.*;
import java.net.*;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.*;

public class ChatClient {
    private static final String SETTINGS_FILE = "settings.txt";
    private static final String LOG_FILE = "client.log";
    private String host;
    private int port;
    private String username;

    public static void main(String[] args) {
        new ChatClient().start();
    }

    private void start() {
        loadSettings();
        try (Socket socket = new Socket(host, port);
             BufferedReader console = new BufferedReader(new InputStreamReader(System.in, StandardCharsets.UTF_8));
             PrintWriter out = new PrintWriter(new OutputStreamWriter(socket.getOutputStream(), StandardCharsets.UTF_8), true);
             BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream(), StandardCharsets.UTF_8))) {

            System.out.print("Введите имя: ");
            username = console.readLine();
            out.println(username);

            // поток чтения сообщений
            Thread readerThread = new Thread(() -> {
                String msg;
                try {
                    while ((msg = in.readLine()) != null) {
                        log(msg);
                        System.out.println(msg);
                    }
                } catch (IOException ignored) {}
            });
            readerThread.setDaemon(true);
            readerThread.start();

            // поток отправки сообщений
            String input;
            while ((input = console.readLine()) != null) {
                out.println(input);
                log(getTime() + " " + username + ": " + input);
                if ("/exit".equalsIgnoreCase(input)) {
                    break;
                }
            }
        } catch (IOException e) {
            log("Ошибка клиента: " + e.getMessage());
        }
    }

    private void loadSettings() {
        try (BufferedReader br = new BufferedReader(
                new InputStreamReader(new FileInputStream(SETTINGS_FILE), StandardCharsets.UTF_8))) {
            Properties props = new Properties();
            props.load(br);
            host = props.getProperty("host", "localhost");
            port = Integer.parseInt(props.getProperty("port", "8080"));
        } catch (IOException e) {
            host = "localhost";
            port = 8080;
        }
    }

    private void log(String msg) {
        try (Writer fw = new OutputStreamWriter(new FileOutputStream(LOG_FILE, true), StandardCharsets.UTF_8)) {
            fw.write(msg + "\n");
        } catch (IOException ignored) {}
    }

    private String getTime() {
        return new SimpleDateFormat("HH:mm:ss").format(new Date());
    }
}
