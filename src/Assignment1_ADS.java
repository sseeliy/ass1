import java.util.Scanner;

public class Assignment1_ADS {

    // Task 1
    public static void printDigits(int n) {
        if (n < 10) {
            System.out.println(n);
        } else {
            printDigits(n / 10);
            System.out.println(n % 10);
        }
    }

    // Task 2
    public static int sumArray(int[] arr, int index) {
        if (index == arr.length - 1) {
            return arr[index];
        }
        return arr[index] + sumArray(arr, index + 1);
    }

    // Task 3
    public static boolean isPrime(int n, int divisor) {
        if (n <= 1) return false;
        if (divisor == 1) return true;
        if (n % divisor == 0) return false;
        return isPrime(n, divisor - 1);
    }

    // Task 4
    public static int factorial(int n) {
        if (n == 0 || n == 1) return 1;
        return n * factorial(n - 1);
    }

    // Task 5
    public static int fibonacci(int n) {
        if (n == 0) return 0;
        if (n == 1) return 1;
        return fibonacci(n - 1) + fibonacci(n - 2);
    }

    // Task 6
    public static int power(int a, int n) {
        if (n == 0) return 1;
        return a * power(a, n - 1);
    }

    // Task 7
    public static void readAndReverse(Scanner sc, int n) {
        if (n == 0) return;
        int num = sc.nextInt();
        readAndReverse(sc, n - 1);
        System.out.print(num + " ");
    }

    // Task 8
    public static String onlyDigits(String s, int index) {
        if (index == s.length()) return "Yes";
        if (!Character.isDigit(s.charAt(index))) return "No";
        return onlyDigits(s, index + 1);
    }

    // Task 9
    public static int countCharacters(String s, int index) {
        if (index == s.length()) return 0;
        return 1 + countCharacters(s, index + 1);
    }

    // Task 10
    public static int gcd(int a, int b) {
        if (b == 0) return a;
        return gcd(b, a % b);
    }

    // MAIN METHOD
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Task 1: Print Digits ===");
        System.out.print("Enter a number: ");
        int num1 = scanner.nextInt();
        printDigits(num1);

        System.out.println("\n=== Task 2: Average of Elements ===");
        System.out.print("Enter number of elements: ");
        int n2 = scanner.nextInt();
        int[] arr2 = new int[n2];
        System.out.print("Enter elements: ");
        for (int i = 0; i < n2; i++) {
            arr2[i] = scanner.nextInt();
        }
        int sum = sumArray(arr2, 0);
        double avg = (double) sum / n2;
        System.out.println("Average: " + avg);

        System.out.println("\n=== Task 3: Prime Number Check ===");
        System.out.print("Enter a number: ");
        int num3 = scanner.nextInt();
        if (isPrime(num3, num3 / 2)) {
            System.out.println("Prime");
        } else {
            System.out.println("Composite");
        }

        System.out.println("\n=== Task 4: Factorial ===");
        System.out.print("Enter a number: ");
        int num4 = scanner.nextInt();
        System.out.println("Factorial: " + factorial(num4));

        System.out.println("\n=== Task 5: Fibonacci ===");
        System.out.print("Enter n: ");
        int num5 = scanner.nextInt();
        System.out.println("Fibonacci(" + num5 + ") = " + fibonacci(num5));

        System.out.println("\n=== Task 6: Power Function ===");
        System.out.print("Enter base and exponent: ");
        int a6 = scanner.nextInt();
        int n6 = scanner.nextInt();
        System.out.println(a6 + "^" + n6 + " = " + power(a6, n6));

        System.out.println("\n=== Task 7: Reverse Output ===");
        System.out.print("Enter number of elements: ");
        int n7 = scanner.nextInt();
        System.out.print("Enter " + n7 + " numbers: ");
        readAndReverse(scanner, n7);
        System.out.println();

        System.out.println("\n=== Task 8: Check Digits in String ===");
        System.out.print("Enter a string: ");
        String s8 = scanner.next();
        System.out.println(onlyDigits(s8, 0));

        System.out.println("\n=== Task 9: Count Characters in a String ===");
        System.out.print("Enter a string: ");
        String s9 = scanner.next();
        System.out.println("Length: " + countCharacters(s9, 0));

        System.out.println("\n=== Task 10: Greatest Common Divisor (GCD) ===");
        System.out.print("Enter two numbers: ");
        int a10 = scanner.nextInt();
        int b10 = scanner.nextInt();
        System.out.println("GCD: " + gcd(a10, b10));

        scanner.close();
    }
}