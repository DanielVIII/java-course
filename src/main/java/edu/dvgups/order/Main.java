package edu.dvgups.order;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Добро пожаловать в систему посылок!");
        // Вот здесь добавили перевод команд
        System.out.println(
                "Доступные команды: send (отправить), parseTrack (распознать трек), exit (выход), debug (отладка)");

        while (true) {
            System.out.print("> ");
            String command = scanner.nextLine().trim();

            if (command.equalsIgnoreCase("exit")) {
                System.out.println("Выход из программы.");
                break;
            }

            if (command.equalsIgnoreCase("debug")) {
                try {
                    new Parcel("DEBUG", 60);
                } catch (OverweightException e) {
                    System.out.println("Режим отладки - трассировка стека:");
                    e.printStackTrace();
                }
                continue;
            }

            if (command.equalsIgnoreCase("send")) {
                try {
                    System.out.print("Введите трек-номер: ");
                    String track = scanner.nextLine();
                    System.out.print("Введите вес посылки (кг): ");
                    double weight = Double.parseDouble(scanner.nextLine());

                    Parcel parcel = new Parcel(track, weight);
                    System.out.println("Успешно: " + parcel);
                    LoggerService.log("Успешно отправлена " + parcel);
                } catch (NumberFormatException e) {
                    System.out.println(
                            "Ошибка: неверный формат числа. Введите число (например, 12.5)");
                } catch (OverweightException e) {
                    System.out.println("Бизнес-ошибка: " + e.getMessage());
                }
            } else if (command.equalsIgnoreCase("parseTrack")) {
                try {
                    System.out.print("Введите номер трека (только цифры): ");
                    String track = scanner.nextLine();
                    int trackNum = Integer.parseInt(track);
                    Parcel parcel = new Parcel(String.valueOf(trackNum), 10.0);
                    System.out.println("Трек распознан: " + parcel);
                    LoggerService.log("Трек распознан: " + parcel);
                } catch (NumberFormatException e) {
                    System.out.println("Ошибка: трек-номер должен состоять только из цифр!");
                } catch (OverweightException e) {
                    System.out.println("Ошибка: " + e.getMessage());
                }
            } else {
                // И здесь тоже добавили перевод
                System.out.println(
                        "Неизвестная команда. Доступно: send (отправить), parseTrack (распознать), exit (выход)");
            }
        }
        scanner.close();
    }
}