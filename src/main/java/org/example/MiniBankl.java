package org.example;

import java.util.ArrayList;
import java.util.HashMap;

public class MiniBankl {
    public static void main(String[] args) {
        HashMap<String, Double> accounts = new HashMap<>();
        accounts.put("ACC-01", 10000.0);
        accounts.put("ACC-02", 2500.0);

       ArrayList<String> history = new ArrayList<>();


       transfer(accounts, history, "ACC-01", "ACC-02", 3000.0);
       transfer(accounts, history, "ACC-01", "ACC-02", 50000.0);
       transfer(accounts, history, "ACC-01", "ACC-99", 500.0);

       System.out.println("Итоговые балансы: " + accounts);
        System.out.println("История операций: ");
        for (String record : history){
            System.out.println("- " + record);
        }
    }
    public static void transfer(HashMap<String, Double> accounts,
                                ArrayList<String> history,
                                String from, String to, double amount) {
        if (!accounts.containsKey(from) || !accounts.containsKey(to)) {
            history.add("Отказ: один из счетов не найден (" + from + " -> " + to + ")");
            return;
        }
        double fromBalance = accounts.get(from);
        if (fromBalance >= amount) {
            accounts.put(from, fromBalance - amount);
            accounts.put(to, accounts.get(to) + amount);
            history.add("Успешно: перевод " + amount + "руб. с " + from + "на " + to);
        } else {
            history.add("Отказ: недостаточно средств на " + from + " для перевода " + amount + "руб.");
        }
    }
}
