package com.example;

import java.util.Objects;
import java.util.OptionalInt;

public class Person {
    protected final String name;
    protected final String surname;
    private Integer age;
    private String address;

    public Person(String name, String surname) {
        this(name, surname, null, null);
    }

    public Person(String name, String surname, int age) {
        this(name, surname, age, null);
    }

    Person(String name, String surname, Integer age, String address) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Имя не может быть пустым");
        }
        if (surname == null || surname.isBlank()) {
            throw new IllegalArgumentException("Фамилия не может быть пустой");
        }
        if (age != null && age < 0) {
            throw new IllegalArgumentException("Возраст не может быть отрицательным: " + age);
        }
        this.name = name;
        this.surname = surname;
        this.age = age;
        this.address = address;
    }

    public boolean hasAge() {
        return age != null;
    }

    public boolean hasAddress() {
        return address != null && !address.isBlank();
    }

    public String getName() {
        return name;
    }

    public String getSurname() {
        return surname;
    }

    public OptionalInt getAge() {
        return age == null ? OptionalInt.empty() : OptionalInt.of(age);
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        if (address != null && address.isBlank()) {
            throw new IllegalArgumentException("Адрес, если задан, не может быть пустой строкой");
        }
        this.address = address;
    }

    public void happyBirthday() {
        if (!hasAge()) {
            throw new IllegalStateException("Невозможно увеличить возраст: возраст человека неизвестен");
        }
        this.age = this.age + 1;
    }

    public PersonBuilder newChildBuilder() {
        return new PersonBuilder()
                .setSurname(this.surname)
                .setAddress(this.address)
                .setAge(0);
    }

    @Override
    public String toString() {
        String ageStr = hasAge() ? String.valueOf(age) : "неизв.";
        String addrStr = hasAddress() ? address : "адрес не указан";
        return name + " " + surname + " (возраст: " + ageStr + ", город: " + addrStr + ")";
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, surname, age, address);
    }
}