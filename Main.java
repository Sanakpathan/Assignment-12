import java.util.Scanner;

public class Main {

    public static int fibRecursive(int n) {
        if (n <= 1) return n;
        return fibRecursive(n - 1) + fibRecursive(n - 2);
    }

    public static int fibIterative(int n) {
        if (n <= 1) return n;

        int a = 0, b = 1, c = 0;
        for (int i = 2; i <= n; i++) {
            c = a + b;
            a = b;
            b = c;
        }
        return c;
    }

    public static String decToBinRecursive(int n) {
        if (n == 0) return "0";
        if (n == 1) return "1";
        return decToBinRecursive(n / 2) + (n % 2);
    }

    public static String decToBinIterative(int n) {
        if (n == 0) return "0";

        StringBuilder binary = new StringBuilder();
        while (n > 0) {
            binary.append(n % 2);
            n /= 2;
        }
        return binary.reverse().toString();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter n for Fibonacci: ");
        int n = sc.nextInt();

        System.out.println("Fibonacci Recursive: " + fibRecursive(n));
        System.out.println("Fibonacci Iterative: " + fibIterative(n));

        System.out.print("Enter decimal number to convert to binary: ");
        int d = sc.nextInt();

        System.out.println("Binary Recursive: " + decToBinRecursive(d));
        System.out.println("Binary Iterative: " + decToBinIterative(d));
    }
}
