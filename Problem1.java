import java.util.Scanner;

class Calculator {
    public double calculate(double a, double b, String operation) {
        switch (operation.toLowerCase()) {
            case "add":
                return a + b;
            case "sub":
            case "subtract":
                return a - b;
            case "mul":
            case "multiply":
                return a * b;
            case "div":
            case "divide":
                if (b == 0) {
                    System.out.println("Error: Cannot divide by zero.");
                    return 0;
                }
                return a / b;
            default:
                System.out.println("Invalid operation!");
                return 0;
        }
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter value of a: ");
        double a = sc.nextDouble();

        System.out.print("Enter value of b: ");
        double b = sc.nextDouble();

        System.out.print("Enter operation (add/sub/mul/div): ");
        String operation = sc.next();

        Calculator calc = new Calculator();
        double result = calc.calculate(a, b, operation);

        System.out.println("Result = " + result);

        sc.close();
    }
}



Input: 
a = 10
b = 5
operation = add

Output: 
Result = 15.0



