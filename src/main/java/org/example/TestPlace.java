package org.example;

import java.util.Random;

public class TestPlace {
    public static void main(String[] args) {
        Random random = new Random();
        int score = random.nextInt(101);

        System.out.print("Выпало баллов:" + score);

        if (score >= 95) {
            System.out.print(" Оценка: S+");
        } else if (score >= 90) {
            System.out.print(" Оцкенка: S");
        } else if (score >= 75) {
            System.out.print(" Оценка: A");
        }  else if (score >= 50) {
            System.out.print(" Оценка: B");
        } else if (score >= 30) {
            System.out.print(" Оценка: D");
        } else {
            System.out.print(" Оценка: F");
        }
    }
}
