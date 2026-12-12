package ru.itis.inf601.lab1_12.payment;
import java.util.Scanner;

public class Main {
    public void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Введите сумму платежа");
        int sum = scanner.nextInt();
        System.out.println("Введите номер счета");
        String account = scanner.nextLine();
        scanner.nextLine();
        System.out.println("Выберите способ платежа: 1 - карта, 2 - QR-код");
        int paymentSelect = scanner.nextInt();
        scanner.nextLine();

        IPaymentSystem paymentSystem = null;
        switch (paymentSelect) {
            case 1:
                System.out.println("Введите номер карты");
                String card = scanner.nextLine();
                paymentSystem = new PayByCard(card);
                break;
            case 2:
                System.out.println("Введите номер телефона и название банка");
                String phone = scanner.nextLine();
                String bank = scanner.nextLine();
                paymentSystem = new PayByQR(phone, bank);
                break;
        }
        PaymentService paymentService = new PaymentService(paymentSystem);
        paymentService.paySum(sum, account);
    }
}
