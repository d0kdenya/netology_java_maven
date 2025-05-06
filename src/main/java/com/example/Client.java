package com.example;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class Client {
    public static void main(String[] args) {
        String host = "localhost";
        int port = 8080;
        String messageToServer = "Alice";

        System.out.printf("Клиент подключается к %s:%d...%n", host, port);
        try (Socket socket = new Socket(host, port);
             PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
             BufferedReader in = new BufferedReader(
                     new InputStreamReader(socket.getInputStream()))) {

            out.println(messageToServer);
            System.out.println("Отправлено серверу: " + messageToServer);

            String response = in.readLine();
            System.out.println("Получен ответ от сервера: " + response);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
