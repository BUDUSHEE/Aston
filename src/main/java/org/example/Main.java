package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        task1(scanner);
        task2(scanner);
        task3();

        scanner.close();
    }
    //1
    public static void task1(Scanner scanner){
        System.out.println("ZADANIE 1");
        System.out.println("сравнение челых чисел A и B");

        int a = scanner.nextInt();
        int b = scanner.nextInt();
        scanner.nextLine();

        if (a > b) {
            System.out.println("a > b");
        } else if (a < b) {
            System.out.println("a < b");
        } else {
            System.out.println("a = b");
        }
        System.out.println("Slozhenie " + (a + b));
        System.out.println("Vichitanie " + (a - b));
        System.out.println("Ymnozhenie " + (a * b));

        if (b != 0) {
            System.out.println("Delenie " + (a / b) + " s Ostatkom " + (a % b));
        }else {
            System.out.println("на ноль делить нельзя");
        }
        System.out.println("--------------------------------------------");
    }
    //2
    public static void task2(Scanner scanner) {
//        Scanner scanner1 = new Scanner(System.in);

        System.out.println("ZADANIE 2");
        System.out.println("сравнение строк на идентичность");

        String scannerA = scanner.nextLine();
        String scannerB = scanner.nextLine();
        if (scannerA.equals(scannerB)) {
            System.out.println("Строки идентичны");
        } else {
            System.out.println("Строки неидентичны");
        }
        System.out.println("--------------------------------------------");
    }
    //3
    public static void task3() {
        System.out.println("ZADANIE 3");
        System.out.println("вывод четных чисел от 1 до 10");
        int [] numbers = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        for (int num : numbers) {
            if (num % 2 == 0 ){
                System.out.println(num);
            }
        }
    }
}