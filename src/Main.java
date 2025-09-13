import java.util.Scanner;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("=== ЗАДАЧА 1: РАБОТА С ЧИСЛАМИ ===");
        System.out.print("Введите первое число (a): ");
        int a = scanner.nextInt();
        System.out.print("Введите второе число (b): ");
        int b = scanner.nextInt();
        scanner.nextLine();
        
        if (a > b) {
            System.out.println("a > b");
        } else if (a < b) {
            System.out.println("a < b");
        } else {
            System.out.println("a = b");
        }
        
        System.out.println("Сложение: " + a + " + " + b + " = " + (a + b));
        System.out.println("Вычитание: " + a + " - " + b + " = " + (a - b));
        System.out.println("Умножение: " + a + " * " + b + " = " + (a * b));
        if (b != 0) {
            System.out.println("Деление: " + a + " / " + b + " = " + (a / b));
        } else {
            System.out.println("Деление на ноль невозможно!");
        }
        
        System.out.println("\n=== ЗАДАЧА 2: СРАВНЕНИЕ СТРОК ===");
        System.out.print("Введите первую строку (a): ");
        String str1 = scanner.nextLine();
        System.out.print("Введите вторую строку (b): ");
        String str2 = scanner.nextLine();
        
        if (str1.equals(str2)) {
            System.out.println("Строки идентичны");
        } else {
            System.out.println("Строки неидентичны");
        }
        
        System.out.println("\n=== ЗАДАЧА 3: ЧЕТНЫЕ ЧИСЛА В МАССИВЕ ===");
        int[] numbers = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        System.out.println("Исходный массив: " + Arrays.toString(numbers));
        System.out.print("Четные числа: ");
        
        for (int number : numbers) {
            if (number % 2 == 0) {
                System.out.print(number + " ");
            }
        }
        
        scanner.close();
    }
}