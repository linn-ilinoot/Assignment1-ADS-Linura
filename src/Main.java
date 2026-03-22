import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int choice;

        do {
            // Показываем меню
            System.out.println("\n=================================");
            System.out.println("        RECURSION TASKS MENU");
            System.out.println("=================================");
            System.out.println("1. Task 1 - Print Digits");
            System.out.println("2. Task 2 - Average of Elements");
            System.out.println("3. Task 3 - Prime Number Check");
            System.out.println("4. Task 4 - Factorial");
            System.out.println("5. Task 5 - Fibonacci");
            System.out.println("6. Task 6 - Power Function");
            System.out.println("7. Task 7 - Reverse Output");
            System.out.println("8. Task 8 - Check Digits in String");
            System.out.println("9. Task 9 - Count Characters");
            System.out.println("10. Task 10 - GCD");
            System.out.println("0. Exit");
            System.out.println("=================================");
            System.out.print("Choose a task (0-10): ");
            choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    task1(scanner);
                    break;
                case 2:
                    task2(scanner);
                    break;
                case 3:
                    task3(scanner);
                    break;
                case 4:
                    task4(scanner);
                    break;
                case 5:
                    task5(scanner);
                    break;
                case 6:
                    task6(scanner);
                    break;
                case 7:
                    task7(scanner);
                    break;
                case 8:
                    task8(scanner);
                    break;
                case 9:
                    task9(scanner);
                    break;
                case 10:
                    task10(scanner);
                    break;
                case 0:
                    System.out.println("Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice! Please choose 0-10");
            }
        } while (choice != 0);

        scanner.close();
    }

    // Task 1: Print digits
    public static void task1(Scanner scanner) {
        System.out.println("\n--- Task 1: Print Digits ---");
        System.out.print("Enter a number: ");
        int num = scanner.nextInt();
        System.out.println("Digits:");
        printDigits(num);
    }

    public static void printDigits(int n) {
        if (n < 10) {
            System.out.println(n);
        } else {
            printDigits(n / 10);
            System.out.println(n % 10);
        }
    }

    // Task 2: Average of Elements
    public static void task2(Scanner scanner) {
        System.out.println("\n--- Task 2: Average of Elements ---");
        System.out.print("Enter number of elements: ");
        int n = scanner.nextInt();
        int[] arr = new int[n];
        System.out.print("Enter " + n + " numbers: ");
        for (int i = 0; i < n; i++) {
            arr[i] = scanner.nextInt();
        }
        int sum = sumArray(arr, 0);
        double avg = (double) sum / n;
        System.out.println("Average: " + avg);
    }

    public static int sumArray(int[] arr, int index) {
        if (index == arr.length) {
            return 0;
        }
        return arr[index] + sumArray(arr, index + 1);
    }

    // Task 3: Prime Number Check
    public static void task3(Scanner scanner) {
        System.out.println("\n--- Task 3: Prime Number Check ---");
        System.out.print("Enter a number: ");
        int num = scanner.nextInt();
        if (isPrime(num, 2)) {
            System.out.println("Prime");
        } else {
            System.out.println("Composite");
        }
    }public static boolean isPrime(int n, int divisor) {
        if (n <= 1) {
            return false;
        }
        if (divisor * divisor > n) {
            return true;
        }
        if (n % divisor == 0) {
            return false;
        }
        return isPrime(n, divisor + 1);
    }

    // Task 4: Factorial
    public static void task4(Scanner scanner) {
        System.out.println("\n--- Task 4: Factorial ---");
        System.out.print("Enter a number: ");
        int num = scanner.nextInt();
        System.out.println("Factorial: " + factorial(num));
    }

    public static int factorial(int n) {
        if (n == 0 || n == 1) {
            return 1;
        }
        return n * factorial(n - 1);
    }

    // Task 5: Fibonacci
    public static void task5(Scanner scanner) {
        System.out.println("\n--- Task 5: Fibonacci ---");
        System.out.print("Enter n: ");
        int num = scanner.nextInt();
        System.out.println("Fibonacci number: " + fibonacci(num));
    }

    public static int fibonacci(int n) {
        if (n == 0) {
            return 0;
        }
        if (n == 1) {
            return 1;
        }
        return fibonacci(n - 1) + fibonacci(n - 2);
    }

    // Task 6: Power Function
    public static void task6(Scanner scanner) {
        System.out.println("\n--- Task 6: Power Function ---");
        System.out.print("Enter base and exponent (a n): ");
        int a = scanner.nextInt();
        int n = scanner.nextInt();
        System.out.println(a + "^" + n + " = " + power(a, n));
    }

    public static int power(int a, int n) {
        if (n == 0) {
            return 1;
        }
        return a * power(a, n - 1);
    }

    // Task 7: Reverse Output
    public static void task7(Scanner scanner) {
        System.out.println("\n--- Task 7: Reverse Output ---");
        System.out.print("Enter number of elements: ");
        int n = scanner.nextInt();
        int[] arr = new int[n];
        System.out.print("Enter " + n + " numbers: ");
        for (int i = 0; i < n; i++) {
            arr[i] = scanner.nextInt();
        }
        System.out.print("Reversed: ");
        printReverse(arr, 0);
        System.out.println();
    }

    public static void printReverse(int[] arr, int index) {
        if (index == arr.length) {
            return;
        }
        printReverse(arr, index + 1);
        System.out.print(arr[index] + " ");
    }

    // Task 8: Check Digits in String
    public static void task8(Scanner scanner) {
        System.out.println("\n--- Task 8: Check Digits in String ---");
        scanner.nextLine(); // clear buffer
        System.out.print("Enter a string: ");
        String s = scanner.nextLine();
        if (isAllDigits(s, 0)) {
            System.out.println("Yes");
        } else {
            System.out.println("No");
        }
    }

    public static boolean isAllDigits(String s, int index) {
        if (index == s.length()) {
            return true;
        }
        char c = s.charAt(index);
        if (c < '0' || c > '9') {
            return false;
        }
        return isAllDigits(s, index + 1);
    }

    // Task 9: Count Characters
    public static void task9(Scanner scanner) {
        System.out.println("\n--- Task 9: Count Characters ---");
        scanner.nextLine(); // clear buffer
        System.out.print("Enter a string: ");
        String s = scanner.nextLine();
        System.out.println("Length: " + stringLength(s, 0));
    }

    public static int stringLength(String s, int index) {
        if (index == s.length()) {
            return 0;
        }
        return 1 + stringLength(s, index + 1);
    }

    // Task 10: GCD
    public static void task10(Scanner scanner) {
        System.out.println("\n--- Task 10: GCD ---");
        System.out.print("Enter two numbers: ");
        int x = scanner.nextInt();
        int y = scanner.nextInt();
        System.out.println("GCD: " + gcd(x, y));
    }

    public static int gcd(int a, int b) {
        if (b == 0) {return a;
        }
        return gcd(b, a % b);
    }
}