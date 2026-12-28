import java.util.Scanner;
public class t2 {
    public static void performOperations(int[] numbers) {
        int n = numbers.length;
        // Bubble Sort algorithm
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (numbers[j] > numbers[j + 1]) {
                    // Swap elements
                    int temp = numbers[j];
                    numbers[j] = numbers[j + 1];
                    numbers[j + 1] = temp;
                }
            }
        }
        System.out.println("\nSorted numbers:");
        for (int i = 0; i < n; i++) {
            System.out.print(numbers[i] + " ");
        }
        // Find second lowest and second highest
        int secondLowest = numbers[1];
        int secondHighest = numbers[n - 2];
        System.out.println("\n\nSecond Lowest Number: "+ secondLowest);
        System.out.println("Second Highest Number: "+ secondHighest);
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] numbers = new int[5];
        System.out.println("===== ARRAY OPERATIONS =====");
        for (int i = 0; i < 5; i++) {
            boolean isDuplicate;
            do {
                System.out.print(
                    "Enter number " + (i + 1) + ": "
                );
                while (!scanner.hasNextInt()) {
                    System.out.println(
                        "Invalid input! Enter an integer."
                    );
                    scanner.next();
                    System.out.print(
                        "Enter number " + (i + 1) + ": "
                    );
                }
                numbers[i] = scanner.nextInt();
                isDuplicate = false;
                // Check for duplicate numbers
                for (int j = 0; j < i; j++) {
                    if (numbers[i] == numbers[j]) {
                        isDuplicate = true;
                        System.out.println(
                            "Number already entered! "
                            + "Enter a different number."
                        );
                        break;
                    }
                }
            } while (isDuplicate);
        }
        // Call method to perform array operations
        performOperations(numbers);
        scanner.close();
    }
}

