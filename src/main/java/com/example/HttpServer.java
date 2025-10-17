package com.example;

import java.io.*;
import java.net.*;
import java.util.concurrent.*;

public class HttpServer {
    private final int port;
    private final ExecutorService executor = Executors.newFixedThreadPool(64);

    public HttpServer(int port) {
        this.port = port;
    }

    public void start() throws IOException {
        ServerSocket serverSocket = new ServerSocket(port);
        System.out.println("Server started on port " + port);

        while (true) {
            Socket socket = serverSocket.accept();
            executor.submit(new ClientHandler(socket));
        }
    }

    public static void main(String[] args) throws IOException {
        new HttpServer(9999).start();
    }
}