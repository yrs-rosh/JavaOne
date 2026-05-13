
import java.util.Scanner;

class Calculator {
    public int add(int a, int b) {
        return a + b;
    }
    public int subtract(int a, int b) {
        return a - b;
    }
    public int multiply(int a, int b) {
        return a * b;
    }
    public int divide(int a, int b) {
        if (b == 0) {
            throw new IllegalArgumentException("Cannot divide by zero");
        }
        return a / b;
    }
}

class Hello {
    public static void main(String[] a) {
        int x = 5;
        int y = 3;
        Calculator calc = new Calculator();
        Scanner sc = new Scanner(System.in);

        String input = sc.nextLine(); 

        if (input.equals("add")) {
            System.out.println(calc.add(x, y));
        } else if (input.equals("subtract")) {
            System.out.println(calc.subtract(x, y));
        } else if (input.equals("multiply")) {
            System.out.println(calc.multiply(x, y));
        } else if (input.equals("divide")) {
            System.out.println(calc.divide(x, y));
        } else {
            System.out.println("Invalid operation");
        }

        sc.close();
    }

}
