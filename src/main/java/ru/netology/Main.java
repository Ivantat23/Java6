package ru.netology;

import ru.netology.java6.services.MonthsOfRest;

public class Main {
    public static void main(String[] args) {
        MonthsOfRest service = new MonthsOfRest();
        System.out.println(service.calculate(10_000, 3_000, 20_000));
    }
}
