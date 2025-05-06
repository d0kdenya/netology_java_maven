package com.example;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;

public class Server {
    public static void main(String[] args) {
        int port = 8080;
        System.out.printf("Сервер запускается на порту %d...%n", port);
        try (ServerSocket serverSocket = new ServerSocket(port)) {
            Socket clientSocket = serverSocket.accept();
            System.out.println("Новое соединение принято с порта " + clientSocket.getPort());

            try (BufferedReader in = new BufferedReader(
                    new InputStreamReader(clientSocket.getInputStream()));
                 PrintWriter out = new PrintWriter(clientSocket.getOutputStream(), true)) {

                String line = in.readLine();
                System.out.println("Получена строка от клиента: \"" + line + "\" с порта " + clientSocket.getPort());

                String response = String.format("Hi %s, your port is %d", line, clientSocket.getPort());
                out.println(response);
                System.out.println("Отправлено ответное сообщение клиенту.");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
