package CreditCalculator;

import java.util.Scanner;

public class CreditCalculator {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Калькулятор кредита");

        System.out.print("Введите сумму кредита: ");
        double loanAmount = Double.parseDouble(scanner.nextLine());

        System.out.print("Введите годовую процентную ставку: ");
        double annualRate = Double.parseDouble(scanner.nextLine());

        System.out.print("Введите срок кредита в месяцах: ");
        int months = Integer.parseInt(scanner.nextLine());

        if (loanAmount <= 0 || annualRate < 0 || months <= 0) {
            System.out.println("Введены некорректные данные");
            return;
        }

        double monthlyRate = annualRate / 12 / 100;
        double monthlyPayment;

        if (monthlyRate == 0) {
            monthlyPayment = loanAmount / months;
        } else {
            double factor = Math.pow(1 + monthlyRate, months);
            monthlyPayment = loanAmount * (monthlyRate * factor) / (factor - 1);
        }

        double totalPayment = monthlyPayment * months;
        double overpayment = totalPayment - loanAmount;

        System.out.printf("Ежемесячный платёж: %.2f руб.%n", monthlyPayment);
        System.out.printf("Общая сумма выплат: %.2f руб.%n", totalPayment);
        System.out.printf("Переплата: %.2f руб.%n", overpayment);
    }
}
