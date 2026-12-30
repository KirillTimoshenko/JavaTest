public class Main {
    public static void main(String[] args) {
        int[] numbers = {3, 8, 12, 5, 7, 20, 1};

        System.out.println("=== while ===");
        int i = 0;
        int sum = 0;
        while (i < numbers.length) {
            sum += numbers[i];
            i++;
        }
        System.out.println("Сумма: " + sum);

        System.out.println("\n=== for ===");
        for (int j = 5; j > 0; j--) {
            System.out.println(j);
        }

        System.out.println("\n=== foreach ===");
        for (int n : numbers) {
            boolean isEven = n % 2 == 0;
            if (isEven && n > 10) {
                System.out.println(n + ": чётное и больше 10");
            } else if (isEven || n > 6) {
                System.out.println(n + ": чётное или больше 6");
            } else if (!isEven) {
                System.out.println(n + ": нечётное, не больше 6");
            }
        }

        System.out.println("\n=== break / continue ===");
        for (int k = 1; k <= 20; k++) {
            if (k % 3 == 0) {
                continue;
            }
            if (k > 10) {
                break;
            }
            System.out.print(k + " ");
        }
        System.out.println();
    }
}
