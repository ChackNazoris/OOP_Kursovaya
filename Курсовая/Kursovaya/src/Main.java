import appliances.*;
import exceptions.FileReadException;
import exceptions.InvalidPowerException;
import utils.ApplianceUtils;
import utils.FileLoader;

import java.io.*;
import java.util.*;

public class Main {
    private static final String DATA_FILE = "src/appliances.txt";
    private static Scanner scanner = new Scanner(System.in);
    private static List<Appliance> appliances = new ArrayList<>();

    public static void main(String[] args) {
        System.out.println("=== СИСТЕМА УЧЕТА ЭЛЕКТРОПРИБОРОВ ===\n");

        try {
            loadAppliances();
            showMainMenu();
        } catch (Exception e) {
            System.err.println("Ошибка: " + e.getMessage());
        } finally {
            scanner.close();
        }
    }

    private static void loadAppliances() {
        try {
            appliances = FileLoader.loadAppliancesFromFile(DATA_FILE);
            System.out.println("Загружено приборов из файла: " + appliances.size());
        } catch (FileReadException e) {
            System.out.println("Файл не найден или поврежден. Создаем тестовые приборы...");
            appliances = createSampleAppliances();
        }
    }

    private static void showMainMenu() {
        while (true) {
            System.out.println("\n=== ГЛАВНОЕ МЕНЮ ===");
            System.out.println("1. Показать все приборы");
            System.out.println("2. Включить/выключить прибор");
            System.out.println("3. Показать потребляемую мощность");
            System.out.println("4. Сортировка приборов");
            System.out.println("5. Поиск приборов по мощности");
            System.out.println("6. Добавить новый прибор");
            System.out.println("7. Удалить прибор");
            System.out.println("8. Сохранить и выйти");
            System.out.println("9. Сохранить (без выхода)");
            System.out.println("0. Выйти без сохранения");
            System.out.print("Выберите действие: ");

            int choice = getIntInput(0, 9);

            switch (choice) {
                case 1 -> showAllAppliances();
                case 2 -> managePlugStatus();
                case 3 -> showPowerConsumption();
                case 4 -> sortAppliancesMenu();
                case 5 -> searchByPowerMenu();
                case 6 -> addNewAppliance();
                case 7 -> deleteAppliance();
                case 8 -> {
                    saveAppliances();
                    System.out.println("Данные сохранены. Выход...");
                    return;
                }
                case 9 -> {
                    saveAppliances();
                    System.out.println("Данные сохранены!");
                }
                case 0 -> {
                    System.out.println("Выход без сохранения...");
                    return;
                }
            }
        }
    }

    private static void saveAppliances() {
        try (PrintWriter writer = new PrintWriter(new FileWriter(DATA_FILE))) {
            writer.println("# Формат файла: Тип|Название|Мощность|Параметр1|Параметр2|...");
            writer.println("# Refrigerator|Название|Мощность|Объем|1/0(есть морозилка)");
            writer.println("# Television|Название|Мощность|Размер экрана|Разрешение");
            writer.println("# Kettle|Название|Мощность|Емкость|1/0(автоотключение)");
            writer.println("# VacuumCleaner|Название|Мощность|Тип мешка|Уровень шума");

            for (Appliance appliance : appliances) {
                writer.println(appliance);
            }

            System.out.println("Данные успешно сохранены в файл: " + DATA_FILE);
            System.out.println("Сохранено приборов: " + appliances.size());

        } catch (IOException e) {
            System.err.println("Ошибка при сохранении файла: " + e.getMessage());
        }
    }

    private static void showAllAppliances() {
        if (appliances.isEmpty()) {
            System.out.println("Список приборов пуст!");
            return;
        }

        System.out.println("\n=== СПИСОК ВСЕХ ПРИБОРОВ ===");
        for (int i = 0; i < appliances.size(); i++) {
            Appliance appliance = appliances.get(i);
            System.out.printf("%d. %s\n", i + 1, appliance);
        }
    }

    private static void managePlugStatus() {
        if (appliances.isEmpty()) {
            System.out.println("Список приборов пуст!");
            return;
        }

        while (true) {
            System.out.println("\n=== УПРАВЛЕНИЕ ВКЛЮЧЕНИЕМ ПРИБОРОВ ===");
            System.out.println("Текущий статус приборов:");

            for (int i = 0; i < appliances.size(); i++) {
                Appliance appliance = appliances.get(i);
                String status = appliance.isPluggedIn() ? "✓ ВКЛЮЧЕН" : "✗ ВЫКЛЮЧЕН";
                System.out.printf("%d. %s - %s (%d Вт)\n",
                        i + 1,
                        appliance.getName(),
                        status,
                        appliance.getPowerConsumption());
            }

            System.out.println("\nВыберите действие:");
            System.out.println("1. Включить прибор");
            System.out.println("2. Выключить прибор");
            System.out.println("3. Переключить состояние (вкл/выкл)");
            System.out.println("0. Вернуться в главное меню");
            System.out.print("Выберите действие: ");

            int action = getIntInput(0, 3);

            if (action == 0) {
                return;
            }

            System.out.print("Введите номер прибора: ");
            int index = getIntInput(1, appliances.size()) - 1;

            Appliance appliance = appliances.get(index);

            switch (action) {
                case 1 -> {
                    if (appliance.isPluggedIn()) {
                        System.out.println("Прибор уже включен!");
                    } else {
                        appliance.plugIn();
                        System.out.println("Прибор '" + appliance.getName() + "' включен!");
                    }
                }
                case 2 -> {
                    if (!appliance.isPluggedIn()) {
                        System.out.println("Прибор уже выключен!");
                    } else {
                        appliance.unplug();
                        System.out.println("Прибор '" + appliance.getName() + "' выключен!");
                    }
                }
                case 3 -> {
                    if (appliance.isPluggedIn()) {
                        appliance.unplug();
                        System.out.println("Прибор '" + appliance.getName() + "' выключен!");
                    } else {
                        appliance.plugIn();
                        System.out.println("Прибор '" + appliance.getName() + "' включен!");
                    }
                }
            }

            // Спросить, хочет ли пользователь продолжить
            System.out.print("\nПродолжить управление приборами? (1 - да, 0 - нет): ");
            int continueChoice = getIntInput(0, 1);
            if (continueChoice == 0) {
                return;
            }
        }
    }

    private static void showPowerConsumption() {
        int totalPower = ApplianceUtils.calculateTotalPowerConsumption(appliances);
        int pluggedInCount = ApplianceUtils.getPluggedInAppliances(appliances).size();

        System.out.println("\n=== ПОТРЕБЛЯЕМАЯ МОЩНОСТЬ ===");
        System.out.printf("Всего приборов: %d\n", appliances.size());
        System.out.printf("Включено приборов: %d\n", pluggedInCount);
        System.out.printf("Общая потребляемая мощность: %d Вт\n", totalPower);

        if (pluggedInCount > 0) {
            System.out.println("\nВключенные приборы:");
            for (Appliance appliance : appliances) {
                if (appliance.isPluggedIn()) {
                    System.out.printf("  %s (%d Вт)\n",
                            appliance.getName(),
                            appliance.getPowerConsumption());
                }
            }
        }
    }

    private static void sortAppliancesMenu() {
        System.out.println("\n=== СОРТИРОВКА ПРИБОРОВ ===");
        System.out.println("1. По мощности (возрастание)");
        System.out.println("2. По мощности (убывание)");
        System.out.println("3. По названию (А-Я)");
        System.out.println("4. По названию (Я-А)");
        System.out.println("0. Назад");
        System.out.print("Выберите: ");

        int choice = getIntInput(0, 4);

        switch (choice) {
            case 1 -> {
                ApplianceUtils.sortByPower(appliances);
                System.out.println("Отсортировано по мощности (возрастание):");
                showAllAppliances();
            }
            case 2 -> {
                ApplianceUtils.sortByPower(appliances);
                Collections.reverse(appliances);
                System.out.println("Отсортировано по мощности (убывание):");
                showAllAppliances();
            }
            case 3 -> {
                ApplianceUtils.sortByName(appliances);
                System.out.println("Отсортировано по названию (А-Я):");
                showAllAppliances();
            }
            case 4 -> {
                ApplianceUtils.sortByName(appliances);
                Collections.reverse(appliances);
                System.out.println("Отсортировано по названию (Я-А):");
                showAllAppliances();
            }
            case 0 -> { return; }
        }
    }

    private static void searchByPowerMenu() {
        System.out.println("\n=== ПОИСК ПО МОЩНОСТИ ===");

        try {
            System.out.print("Введите минимальную мощность (Вт): ");
            int minPower = getIntInput(0, 10000);

            System.out.print("Введите максимальную мощность (Вт): ");
            int maxPower = getIntInput(minPower, 10000);

            List<Appliance> found = ApplianceUtils.findAppliancesInPowerRange(
                    appliances, minPower, maxPower);

            System.out.printf("\nНайдено приборов: %d (диапазон: %d - %d Вт)\n",
                    found.size(), minPower, maxPower);

            if (!found.isEmpty()) {
                for (Appliance appliance : found) {
                    System.out.printf("  %s - %d Вт (%s)\n",
                            appliance.getName(),
                            appliance.getPowerConsumption(),
                            appliance.isPluggedIn() ? "включен" : "выключен");
                }
            }
        } catch (InvalidPowerException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }

    private static void addNewAppliance() {
        System.out.println("\n=== ДОБАВЛЕНИЕ НОВОГО ПРИБОРА ===");
        System.out.println("Выберите тип прибора:");
        System.out.println("1. Холодильник");
        System.out.println("2. Телевизор");
        System.out.println("3. Чайник");
        System.out.println("4. Пылесос");
        System.out.println("0. Назад");
        System.out.print("Выберите: ");

        int typeChoice = getIntInput(0, 4);

        if (typeChoice == 0) return;

        System.out.print("Введите название прибора: ");
        String name = scanner.nextLine();

        if (name.trim().isEmpty()) {
            System.out.println("Ошибка: название не может быть пустым!");
            return;
        }

        System.out.print("Введите мощность (Вт): ");
        int power = getIntInput(1, 10000);

        try {
            Appliance newAppliance = null;

            switch (typeChoice) {
                case 1 -> {
                    System.out.print("Введите объем (л): ");
                    int volume = getIntInput(1, 1000);
                    System.out.print("Есть морозилка? (1 - да, 0 - нет): ");
                    boolean hasFreezer = getIntInput(0, 1) == 1;
                    newAppliance = new Refrigerator(name, power, volume, hasFreezer);
                }
                case 2 -> {
                    System.out.print("Введите размер экрана (дюймы): ");
                    int screenSize = getIntInput(1, 200);
                    scanner.nextLine();
                    System.out.print("Введите разрешение: ");
                    String resolution = scanner.nextLine();
                    if (resolution.trim().isEmpty()) {
                        System.out.println("Ошибка: разрешение не может быть пустым!");
                        return;
                    }
                    newAppliance = new Television(name, power, screenSize, resolution);
                }
                case 3 -> {
                    System.out.print("Введите емкость (л): ");
                    double capacity = getDoubleInput(0.1, 10.0);
                    System.out.print("Есть автоотключение? (1 - да, 0 - нет): ");
                    boolean autoShutoff = getIntInput(0, 1) == 1;
                    newAppliance = new Kettle(name, power, capacity, autoShutoff);
                }
                case 4 -> {
                    scanner.nextLine();
                    System.out.print("Введите тип мешка: ");
                    String bagType = scanner.nextLine();
                    if (bagType.trim().isEmpty()) {
                        System.out.println("Ошибка: тип мешка не может быть пустым!");
                        return;
                    }
                    System.out.print("Введите уровень шума (дБ): ");
                    int noiseLevel = getIntInput(1, 120);
                    newAppliance = new VacuumCleaner(name, power, bagType, noiseLevel);
                }
            }

            if (newAppliance != null) {
                appliances.add(newAppliance);
                System.out.println("Прибор успешно добавлен!");

                // Спросить, включить ли прибор сразу
                System.out.print("Включить прибор сразу? (1 - да, 0 - нет): ");
                int plugChoice = getIntInput(0, 1);
                if (plugChoice == 1) {
                    newAppliance.plugIn();
                    System.out.println("Прибор включен!");
                }
            }

        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }

    private static void deleteAppliance() {
        if (appliances.isEmpty()) {
            System.out.println("Список приборов пуст!");
            return;
        }

        showAllAppliances();
        System.out.print("\nВведите номер прибора для удаления (0 - отмена): ");
        int index = getIntInput(0, appliances.size()) - 1;

        if (index == -1) {
            System.out.println("Удаление отменено.");
            return;
        }

        String name = appliances.get(index).getName();
        appliances.remove(index);
        System.out.printf("Прибор '%s' удален!\n", name);
    }

    private static int getIntInput() {
        return getIntInput(Integer.MIN_VALUE, Integer.MAX_VALUE);
    }

    private static int getIntInput(int min, int max) {
        while (true) {
            try {
                int value = scanner.nextInt();
                scanner.nextLine(); // Очистка буфера

                if (value < min || value > max) {
                    System.out.printf("Пожалуйста, введите число от %d до %d: ", min, max);
                    continue;
                }

                return value;
            } catch (InputMismatchException e) {
                System.out.printf("Пожалуйста, введите целое число (от %d до %d): ", min, max);
                scanner.nextLine(); // Очистка некорректного ввода
            }
        }
    }

    private static double getDoubleInput(double min, double max) {
        while (true) {
            try {
                double value = scanner.nextDouble();
                scanner.nextLine(); // Очистка буфера

                if (value < min || value > max) {
                    System.out.printf("Пожалуйста, введите число от %.1f до %.1f: ", min, max);
                    continue;
                }

                return value;
            } catch (InputMismatchException e) {
                System.out.printf("Пожалуйста, введите число (от %.1f до %.1f): ", min, max);
                scanner.nextLine(); // Очистка некорректного ввода
            }
        }
    }

    private static List<Appliance> createSampleAppliances() {
        List<Appliance> sample = new ArrayList<>();

        sample.add(new Refrigerator("Холодильник Samsung", 250, 320, true));
        sample.add(new Television("Телевизор LG", 150, 55, "4K"));
        sample.add(new Kettle("Чайник Philips", 2200, 1.8, true));
        sample.add(new VacuumCleaner("Пылесос Dyson", 900, "циклонный", 75));
        sample.add(new Refrigerator("Холодильник Indesit", 200, 250, false));
        sample.add(new Television("Телевизор Sony", 180, 65, "8K"));

        return sample;
    }
}