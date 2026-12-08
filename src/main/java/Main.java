import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.print("Введите первое число: ");
            double operand1 = scanner.nextDouble();

            while (true) {
                System.out.print("Введите оператор (или C/S): ");
                char operator = scanner.next().charAt(0);

                if (operator == 'c' || operator == 'C') {
                    break;
                } else if (operator == 's' || operator == 'S') {
                    return;
                }

                System.out.print("Введите второе число: ");
                double operand2 = scanner.nextDouble();

                try {
                    operand1 = Calculator.calculate(operand1, operator, operand2);
                    System.out.println("Результат вычисления: " + operand1);
                } catch (ArithmeticException | IllegalArgumentException e) {
                    System.out.println("Ошибка: " + e.getMessage());
                }
            }
        }
    }
}

