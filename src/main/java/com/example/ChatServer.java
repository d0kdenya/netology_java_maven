package com.example;

import java.io.*;
import java.net.*;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.concurrent.*;

public class ChatServer {
    private static final String SETTINGS_FILE = "settings.txt";
    private static final String LOG_FILE = "server.log";
    private int port;
    private final Set<ClientHandler> clients = ConcurrentHashMap.newKeySet();

    public static void main(String[] args) {
        new ChatServer().start();
    }

    private void start() {
        loadSettings();
        try (ServerSocket serverSocket = new ServerSocket(port)) {
            log("Сервер запущен на порту " + port);
            while (true) {
                Socket socket = serverSocket.accept();
                ClientHandler handler = new ClientHandler(socket);
                clients.add(handler);
                new Thread(handler).start();
            }
        } catch (IOException e) {
            log("Ошибка сервера: " + e.getMessage());
        }
    }

    private void loadSettings() {
        try (BufferedReader br = new BufferedReader(
                new InputStreamReader(new FileInputStream(SETTINGS_FILE), StandardCharsets.UTF_8))) {
            Properties props = new Properties();
            props.load(br);
            port = Integer.parseInt(props.getProperty("port", "8080"));
        } catch (IOException e) {
            port = 8080;
        }
    }

    private void log(String msg) {
        try (Writer fw = new OutputStreamWriter(new FileOutputStream(LOG_FILE, true), StandardCharsets.UTF_8)) {
            fw.write(getTime() + " " + msg + "\n");
        } catch (IOException ignored) {}
        System.out.println(msg);
    }

    private String getTime() {
        return new SimpleDateFormat("HH:mm:ss").format(new Date());
    }

    private class ClientHandler implements Runnable {
        private final Socket socket;
        private String username;
        private BufferedReader in;
        private PrintWriter out;

        public ClientHandler(Socket socket) {
            this.socket = socket;
        }

        public void run() {
            try {
                in = new BufferedReader(new InputStreamReader(socket.getInputStream(), StandardCharsets.UTF_8));
                out = new PrintWriter(new OutputStreamWriter(socket.getOutputStream(), StandardCharsets.UTF_8), true);

                username = in.readLine();
                broadcast("Пользователь " + username + " вошёл в чат");

                String msg;
                while ((msg = in.readLine()) != null) {
                    if ("/exit".equalsIgnoreCase(msg)) {
                        break;
                    }
                    broadcast(username + ": " + msg);
                }
            } catch (IOException e) {
                log("Ошибка: " + e.getMessage());
            } finally {
                try {
                    socket.close();
                } catch (IOException ignored) {}
                clients.remove(this);
                broadcast("Пользователь " + username + " вышел из чата");
            }
        }

        private void broadcast(String msg) {
            log(msg);
            for (ClientHandler client : clients) {
                client.out.println(getTime() + " " + msg);
            }
        }
    }
}
