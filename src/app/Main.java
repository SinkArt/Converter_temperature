package app;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Конвертер температури: Цельсій > Фаренгейт");
        System.out.println("--------------------------------------------");
        System.out.println("Введіть температуру в градусах Цельсій (F)");

        double celsius = scanner.nextDouble();

        scanner.close();

        double fahrenheit = (celsius - 9.0 / 5.0) + 32;

        String formattedCelsius = String.format("%.2f", celsius);

        System.out.println("----------------------------------");
        System.out.println(fahrenheit + "F (Цельсій) = ");
        System.out.println(formattedCelsius + "C (Фаренгейт)");
    }
}

