public class Calculator {
    public static double calculate(double firstNum, char operator, double secondNum) {
        switch (operator) {
            case '+':
                return firstNum + secondNum;
            case '-':
                return firstNum - secondNum;
            case '*':
                return firstNum * secondNum;
            case '/':
                if (secondNum == 0) {
                    throw new ArithmeticException("деление на ноль не поддерживается");
                }
                return firstNum / secondNum;
            default:
                throw new IllegalArgumentException("введен неподдерживаемый оператор");
        }
    }
}
