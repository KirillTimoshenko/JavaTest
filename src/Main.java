import java.util.*;
import java.util.stream.Collectors;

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

        //Test task
        List<Person> list = new ArrayList<>();

        list.add(new Person("Alice", 25, "Moscow"));
        list.add(new Person("Bob", 17, "Moscow"));
        list.add(new Person("Charlie", 30, "Saint Petersburg"));
        list.add(new Person("Dave", 20, "Moscow"));
        list.add(new Person("Eve", 19, "Saint Petersburg"));
        list.add(new Person("Frank", 16, "Kazan"));

        //Loop for
        for(Person person : list) {
            if(person.getAge() > 18 && person.getCity().equals("Moscow")) {
                System.out.println(person.getName());
            }
        }

        //Loop foreach
        for(Person person : list) {
            System.out.println(person.getName());
        }

        //Stream
        List<Person> list2 = list.stream().filter(p -> p.getAge() > 18).filter(p -> p.getCity().equals("Moscow")).toList();

        //Тернарный оператор
        int age = 20;
        String ageStatus = age >= 18 ? "взрослый" : "несовершеннолетний";
    }
}
