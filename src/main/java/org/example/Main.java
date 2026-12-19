package org.example;

import java.util.Locale;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        scanner.useLocale(Locale.US);

        System.out.print("Введите начальную сумму вклада: ");
        double initialSum = scanner.nextDouble();

        System.out.print("Введите годовую процентную ставку (%): ");
        double rate = scanner.nextDouble();

        System.out.print("Введите срок вклада в годах: ");
        int years = scanner.nextInt();

        double currentSum = initialSum;

        for (int year = 1; year <= years; year++) {
            currentSum = currentSum + (currentSum * rate / 100);
            System.out.printf("Год %d: %.2f руб.%n", year, currentSum);
        }

        double profit = currentSum - initialSum;
        System.out.printf("Чистая прибыль за %d лет: %.2f руб.%n", years, profit);

        if (profit >= 15000) {
            System.out.println("Вы в плюсе");
        }
    }
}