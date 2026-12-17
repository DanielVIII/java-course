public class Main {
    public static void main(String[] args) {
        System.out.println("Лабораторная работа №4");
        System.out.println("Студент: Левочкин Д.Е. | Группа: БОМ31ТВР | Вариант: 10\n");

        Sensor[] sensors = new Sensor[5];
        sensors[0] = new TempSensor("T-100", "Xiaomi", "Celsius");
        // Тут теперь передаем minRange и maxRange (например, 0 и 500)
        sensors[1] = new PressureSensor("P-200", "Bosch", 0, 500);
        sensors[2] = new HumiditySensor("H-300", "Sonoff", 1.5);
        sensors[3] = new TempSensor("T-200", "Tuya", "Kelvin");
        // Тут тоже передаем два числа (например, 100 и 1200)
        sensors[4] = new PressureSensor("P-500", "Siemens", 100, 1200);

        System.out.println("Полиморфный обход всех датчиков:");
        for (Sensor sensor : sensors) {
            sensor.info();
            System.out.println("Поведение: " + sensor.read());
            System.out.println();
        }

        System.out.println("Специфичная обработка датчиков давления:");
        processPressureSensors(sensors);
    }

    private static void processPressureSensors(Sensor[] sensors) {
        for (Sensor sensor : sensors) {
            if (sensor instanceof PressureSensor ps) {
                // Теперь выводим оба значения диапазона
                System.out.println("Обнаружен датчик давления " + ps.getName() +
                        " с диапазоном от " + ps.getMinRange() +
                        " до " + ps.getMaxRange() + " кПа");
            }
        }
    }
}