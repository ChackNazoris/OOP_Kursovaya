package utils;

import appliances.*;
import exceptions.FileReadException;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.text.NumberFormat;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class FileLoader {

    public static List<Appliance> loadAppliancesFromFile(String filename) throws FileReadException {
        List<Appliance> appliances = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;

            while ((line = reader.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty() || line.startsWith("#")) {
                    continue;
                }

                String[] parts = line.split("\\|");
                if (parts.length < 4) {
                    continue;
                }

                try {
                    String type = parts[0].trim();
                    String name = parts[1].trim();
                    int power = Integer.parseInt(parts[2].trim());

                    Appliance appliance = createAppliance(type, name, power, parts);
                    if (appliance != null) {
                        appliances.add(appliance);
                    }
                } catch (Exception e) {
                    System.err.println("Ошибка в строке: " + line + " - " + e.getMessage());
                }
            }

        } catch (IOException e) {
            throw new FileReadException("Не удалось прочитать файл: " + filename, e);
        }

        return appliances;
    }

    private static Appliance createAppliance(String type, String name, int power, String[] parts) {
        switch (type) {
            case "Refrigerator":
                if (parts.length >= 5) {
                    int volume = Integer.parseInt(parts[3].trim());
                    boolean hasFreezer = parts[4].trim().equals("1");
                    return new Refrigerator(name, power, volume, hasFreezer);
                }
                break;

            case "Television":
                if (parts.length >= 5) {
                    int screenSize = Integer.parseInt(parts[3].trim());
                    String resolution = parts[4].trim();
                    return new Television(name, power, screenSize, resolution);
                }
                break;

            case "Kettle":
                if (parts.length >= 5) {
                    // Исправление: обрабатываем числа с запятой как разделителем
                    String capacityStr = parts[3].trim().replace(',', '.');
                    double capacity = Double.parseDouble(capacityStr);
                    boolean autoShutoff = parts[4].trim().equals("1");
                    return new Kettle(name, power, capacity, autoShutoff);
                }
                break;

            case "VacuumCleaner":
                if (parts.length >= 5) {
                    String bagType = parts[3].trim();
                    int noiseLevel = Integer.parseInt(parts[4].trim());
                    return new VacuumCleaner(name, power, bagType, noiseLevel);
                }
                break;
        }

        return null;
    }
}