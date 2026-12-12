package ru.itis.inf601.lab1_12.payment;

public class PayByQR implements IPaymentSystem{

    private String phoneNumber;
    private String bankName;

    public PayByQR(String phoneNumber, String bankName) {
        this.phoneNumber = phoneNumber;
        this.bankName = bankName;
    }

    @Override
    public void pay(int sum, String account) {
        System.out.println("Осуществлен платеж в размере " + sum +  "на счет " + account + " название банка " + bankName + " с номера телефона " + phoneNumber);
    }
}
