import java.util.Scanner;

public class Main {
  private static final Scanner sc = new Scanner(System.in);

  public static void main(String[] args) {
    System.out.println("Практическая работа №1");
    System.out.println("Студент: Левочкин Д.Е. | Группа: БОМ31ТВР | Вариант: 10\n");

    runTask16(args);
    runTask37(args);
    runTask56(args);
    runTask63(args);
  }

  // ЗАДАЧА A (№16)
  private static void runTask16(String[] args) {
    System.out.println("Задача A (№16): Найти расстояние между двумя точками x1 и x2 на числовой оси");
    double x1, x2;

    if (args.length >= 2) {
      x1 = Double.parseDouble(args[0]);
      x2 = Double.parseDouble(args[1]);
    } else {
      System.out.print("Введите координату x1: ");
      x1 = sc.nextDouble();
      System.out.print("Введите координату x2: ");
      x2 = sc.nextDouble();
    }

    double distance = Math.abs(x2 - x1);
    System.out.printf("Результат: Расстояние между точками = %.2f%n%n", distance);
  }

  // ЗАДАЧА B (№37)
  private static void runTask37(String[] args) {
    System.out.println("Задача B (№37): Даны два автомобиля, едущие навстречу друг другу. Найти расстояние между ними через T часов");
    double v1, v2, s, t;

    if (args.length >= 6) {
      v1 = Double.parseDouble(args[2]);
      v2 = Double.parseDouble(args[3]);
      s = Double.parseDouble(args[4]);
      t = Double.parseDouble(args[5]);
    } else {
      System.out.print("Скорость первого автомобиля (V1, км/ч): ");
      v1 = sc.nextDouble();
      System.out.print("Скорость второго автомобиля (V2, км/ч): ");
      v2 = sc.nextDouble();
      System.out.print("Первоначальное расстояние между ними (S, км): ");
      s = sc.nextDouble();
      System.out.print("Время движения в часах (T): ");
      t = sc.nextDouble();
    }

    if (v1 < 0 || v2 < 0 || s < 0 || t < 0) {
      System.out.println("Ошибка валидации: Скорость, расстояние и время не могут быть отрицательными числами.%n%n");
      return;
    }

    double finalDistance = Math.abs(s - (v1 + v2) * t);
    System.out.printf("Результат: Текущее расстояние между автомобилями через %.1f ч. составит = %.2f км%n%n", t, finalDistance);
  }

  // ЗАДАЧА C (№56)
  private static void runTask56(String[] args) {
    System.out.println("Задача C (№56): Даны три числа A, B, C. Если они упорядочены по возрастанию, то удвоить их, иначе изменить знаки на противоположные");
    double a, b, c;

    if (args.length >= 9) {
      a = Double.parseDouble(args[6]);
      b = Double.parseDouble(args[7]);
      c = Double.parseDouble(args[8]);
    } else {
      System.out.print("Число A = ");
      a = sc.nextDouble();
      System.out.print("Число B = ");
      b = sc.nextDouble();
      System.out.print("Число C = ");
      c = sc.nextDouble();
    }

    if (a < b && b < c) {
      System.out.println("Условие возрастания (A < B < C) выполнено. Удваиваем все числа.");
      a *= 2;
      b *= 2;
      c *= 2;
    } else {
      System.out.println("Числа не возрастают. Меняем знаки всех чисел на противоположные.");
      a = -a;
      b = -b;
      c = -c;
    }

    System.out.printf("Результат модификации: A = %.2f, B = %.2f, C = %.2f%n%n", a, b, c);
  }

  // ЗАДАЧА D (№63)
  private static void runTask63(String[] args) {
    System.out.println("Задача D (№63): Даны три вершины прямоугольника со сторонами, параллельными осям координат. Найти его четвертую вершину");
    int x1, y1, x2, y2, x3, y3;

    if (args.length >= 15) {
      x1 = Integer.parseInt(args[9]);
      y1 = Integer.parseInt(args[10]);
      x2 = Integer.parseInt(args[11]);
      y2 = Integer.parseInt(args[12]);
      x3 = Integer.parseInt(args[13]);
      y3 = Integer.parseInt(args[14]);
    } else {
      System.out.println("Введите целочисленные координаты трех вершин:");
      System.out.print("Координаты первой точки (x1 y1 через пробел): ");
      x1 = sc.nextInt();
      y1 = sc.nextInt();
      System.out.print("Координаты второй точки (x2 y2 через пробел): ");
      x2 = sc.nextInt();
      y2 = sc.nextInt();
      System.out.print("Координаты третьей точки (x3 y3 через пробел): ");
      x3 = sc.nextInt();
      y3 = sc.nextInt();
    }

    boolean hasMatchingX = (x1 == x2 || x1 == x3 || x2 == x3);
    boolean hasMatchingY = (y1 == y2 || y1 == y3 || y2 == y3);
    boolean isLine = (x1 == x2 && x2 == x3) || (y1 == y2 && y2 == y3);

    if (!hasMatchingX || !hasMatchingY || isLine) {
      System.out.println("Ошибка валидации: Введенные точки не могут быть вершинами искомого прямоугольника.%n%n");
      return;
    }

    int x4 = (x1 == x2) ? x3 : ((x1 == x3) ? x2 : x1);
    int y4 = (y1 == y2) ? y3 : ((y1 == y3) ? y2 : y1);

    System.out.printf("Результат вычисления четвертой точки: (x4, y4) = (%d, %d)%n%n", x4, y4);
  }
}

