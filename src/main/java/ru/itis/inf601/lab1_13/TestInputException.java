package ru.itis.inf601.lab1_13;

import java.util.Scanner;
import java.util.InputMismatchException;


public class TestInputException {
    public static void main(String[] args) {

        System.out.println("Деление двух целых чисел ");

        boolean goodInput = false;
        while (!goodInput) {
            try {
                Scanner sc = new Scanner(System.in);

                sc = new Scanner(System.in);

                System.out.println("введите два целых числа:");

                int a = sc.nextInt();
                int b = sc.nextInt();

                System.out.println("результат деления " + a / b);
                goodInput = true;
            } catch (InputMismatchException e) {
                System.out.println("не смогли распознать числа, повторите ввод");
            } catch (ArithmeticException e) {
                System.out.println("деление на нуль, повторите ввод");
            }
        }
    }
}
