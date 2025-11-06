import java.util.Scanner;
class TwinPrimes {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the number of elements (n): ");
        int n = scanner.nextInt();

        int[] numbers = new int[n];

        System.out.println("Enter " + n + " numbers:");
        for (int i = 0; i < n; i++) {
            numbers[i] = scanner.nextInt();
        }

        System.out.println("Twin prime pairs from the entered numbers:");
        for (int i = 0; i < n; i++) {
            int num1 = numbers[i];
            if (isPrime(num1)) {
                int num2 = num1 + 2;
                if (isInArray(numbers, num2) && isPrime(num2)) {
                    System.out.println("(" + num1 + ", " + num2 + ")");
                }
                int num3 = num1 - 2;
                if (isInArray(numbers, num3) && isPrime(num3)) {
                    System.out.println("(" + num3 + ", " + num1 + ")");
                }
            }
        }

        scanner.close();
    }

    private static boolean isPrime(int num) {
        if (num <= 1) return false;
        for (int i = 2; i <= Math.sqrt(num); i++) {
            if (num % i == 0) return false;
        }
        return true;
    }

    private static boolean isInArray(int[] arr, int num) {
        for (int i : arr) {
            if (i == num) return true;
        }
        return false;
    }
}

