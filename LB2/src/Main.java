import java.util.Scanner;

public class Main {
    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("Лабораторная работа №2");
        System.out.println("Студент: Левочкин Д.Е. | Группа: БОМ31ТВР | Вариант: 10\n");
        task69();
        task86();
        task126();
        task156();
        task186();
        task226();
    }

    private static void printArray(int[] a) {
        printArray(a, 0, a.length - 1);
    }

    private static void printArray(int[] a, int from, int to) {
        for (int i = from; i <= to; i++) {
            System.out.print(a[i] + " ");
        }
        System.out.println();
    }

    // ЗАДАЧА E(№69)
    private static void task69() {
        System.out.println("Задача E (№69): Описание целого числа");
        System.out.print("Введите целое число: ");
        int num = sc.nextInt();

        if (num == 0) {
            System.out.println("Результат: нулевое число");
        } else {
            String type = (num > 0) ? "положительное " : "отрицательное ";
            String parity = (num % 2 == 0) ? "четное " : "нечетное ";
            System.out.println("Результат: " + type + parity + "число");
        }
        System.out.println();
    }

    //ЗАДАЧА F(№86)
    private static void task86() {
        System.out.println(" Задача F (№86): Целые степени числа A");
        System.out.print("Введите вещественное число A: ");
        double a = sc.nextDouble();
        System.out.print("Введите целое число N (>0): ");
        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("Ошибка: N должно быть больше 0.");
            return;
        }

        double result = 1.0;
        System.out.print("Степени числа: ");
        for (int i = 1; i <= n; i++) {
            result *= a;
            System.out.printf("%.2f ", result);
        }
        System.out.println("\n");
    }

    //ЗАДАЧА G (№126)
    private static void task126() {
        System.out.println("Задача G (№126): Тренировки лыжника");
        System.out.print("Введите процент увеличения P (0 < P < 50): ");
        double p = sc.nextDouble();

        if (p <= 0 || p >= 50) {
            System.out.println("Ошибка: P должно быть в диапазоне от 0 до 50.");
            return;
        }

        int days = 1;
        double dayDistance = 10.0;
        double totalDistance = 10.0;

        while (totalDistance <= 200) {
            days++;
            dayDistance += dayDistance * p / 100.0;
            totalDistance += dayDistance;
        }

        System.out.printf("Результат: превысит 200 км через %d дней, Общий пробег = %.2f км\n\n", days, totalDistance);
    }

    //ЗАДАЧА H (№156)
    private static void task156() {
        System.out.println("Задача H (№156): Элементы перед первым минимумом");
        System.out.print("Введите количество элементов N: ");
        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("Ошибка: N должно быть больше 0.\n");
            return;
        }

        System.out.println("Введите " + n + " целых чисел через пробел:");
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int minVal = arr[0];
        int firstMinIndex = 0;

        for (int i = 1; i < n; i++) {
            if (arr[i] < minVal) {
                minVal = arr[i];
                firstMinIndex = i;
            }
        }

        System.out.println("Результат: элементов перед первым минимумом = " + firstMinIndex);
        System.out.println();
    }

    //ЗАДАЧА I (№186)
    private static void task186() {
        System.out.println("Задача I (№186): Особый вывод массива");
        System.out.print("Введите размер массива N: ");
        int n = sc.nextInt();

        int[] arr = new int[n];
        System.out.println("Введите элементы массива:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.print("Результат вывода: ");
        int left = 0;
        int right = n - 1;
        while (left <= right) {
            if (left == right) {
                System.out.print(arr[left] + " ");
            } else {
                System.out.print(arr[left] + " " + arr[right] + " ");
            }
            left++;
            right--;
        }
        System.out.println("\n");
    }

    //ЗАДАЧА J (№226)
    private static void task226() {
        System.out.println("Задача J (№226): Элементы с порядковыми номерами, кратными 3");
        System.out.print("Введите размер массива N (<= 15): ");
        int n = sc.nextInt();

        int[] a = new int[n];
        System.out.println("Введите элементы массива:");
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        int[] b = new int[n / 3];
        int bSize = 0;

        for (int i = 2; i < n; i += 3) {
            b[bSize] = a[i];
            bSize++;
        }

        System.out.println("Размер полученного массива B: " + bSize);
        System.out.print("Содержимое массива B: ");
        printArray(b);
    }
}