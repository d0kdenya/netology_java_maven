package com.example;

public class Main {
    public static void main(String[] args) {
        Person mom = new PersonBuilder()
                .setName("Анна")
                .setSurname("Вольф")
                .setAge(31)
                .setAddress("Сидней")
                .build();
        Person son = mom.newChildBuilder()
                .setName("Антошка")
                .build();
        System.out.println("У " + mom + " есть сын, " + son);

        son.happyBirthday(); // 0 -> 1
        System.out.println("После дня рождения сына: " + son);

        try {
            // Не хватает обязательных полей
            new PersonBuilder().build();
        } catch (IllegalStateException e) {
            e.printStackTrace();
        }

        try {
            // Возраст недопустимый
            new PersonBuilder().setAge(-100).build();
        } catch (IllegalArgumentException e) {
            e.printStackTrace();
        }

        try {
            // Попытка увеличить возраст, когда он неизвестен
            Person stranger = new PersonBuilder()
                    .setName("Иван")
                    .setSurname("Петров")
                    .build();
            stranger.happyBirthday();
        } catch (IllegalStateException e) {
            e.printStackTrace();
        }
    }
}