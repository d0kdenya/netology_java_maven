package com.example;

import java.io.*;
import java.net.Socket;

public class ClientHandler implements Runnable {
    private final Socket socket;

    public ClientHandler(Socket socket) {
        this.socket = socket;
    }

    @Override
    public void run() {
        try (
                BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
                BufferedWriter out = new BufferedWriter(new OutputStreamWriter(socket.getOutputStream()))
        ) {
            // Читаем первую строку запроса: METHOD PATH VERSION
            String requestLine = in.readLine();
            if (requestLine == null || requestLine.isEmpty()) return;

            String[] parts = requestLine.split(" ");
            if (parts.length != 3) return;

            Request request = new Request(parts[0], parts[1], parts[2]);
            System.out.println("Incoming request: " + request);

            // Пример: обработчик пути /messages
            if ("/messages".equals(request.getPath())) {
                String last = String.join(",", request.getQueryParam("last"));
                sendResponse(out, "Messages requested. last=" + last);
            } else {
                sendResponse(out, "Hello from SimpleHttpServer! Path: " + request.getPath());
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void sendResponse(BufferedWriter out, String body) throws IOException {
        out.write("HTTP/1.1 200 OK\r\n");
        out.write("Content-Type: text/plain; charset=UTF-8\r\n");
        out.write("Content-Length: " + body.getBytes().length + "\r\n");
        out.write("\r\n");
        out.write(body);
        out.flush();
    }
}