package app;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Конвертер температури: Фаренгейт > Цельсій");
        System.out.println("--------------------------------------------");
        System.out.println("Введіть температуру в градусах Фаренгейта (F)");

        double fahrenheit = scanner.nextDouble();

        scanner.close();

        double celsius = (fahrenheit - 32) * 5 / 9;

        String formattedCelsius = String.format("%.2f", celsius);

        System.out.println("----------------------------------");
        System.out.println(fahrenheit + "F (Фаренгейт) = ");
        System.out.println(formattedCelsius + "C (Цельсый)");
    }
}

