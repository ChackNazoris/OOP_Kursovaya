package utils;

import appliances.Appliance;
import exceptions.InvalidPowerException;

import java.util.*;

public class ApplianceUtils {

    public static void sortByPower(List<Appliance> appliances) {
        Collections.sort(appliances);
    }

    public static void sortByName(List<Appliance> appliances) {
        appliances.sort(Comparator.comparing(Appliance::getName));
    }

    public static List<Appliance> findAppliancesInPowerRange(
            List<Appliance> appliances, int minPower, int maxPower)
            throws InvalidPowerException {

        if (minPower < 0 || maxPower < 0 || minPower > maxPower) {
            throw new InvalidPowerException(
                    String.format("Неверный диапазон: %d - %d Вт", minPower, maxPower)
            );
        }

        List<Appliance> result = new ArrayList<>();
        for (Appliance appliance : appliances) {
            int power = appliance.getPowerConsumption();
            if (power >= minPower && power <= maxPower) {
                result.add(appliance);
            }
        }
        return result;
    }

    public static int calculateTotalPowerConsumption(List<Appliance> appliances) {
        int total = 0;
        for (Appliance appliance : appliances) {
            if (appliance.isPluggedIn()) {
                total += appliance.getPowerConsumption();
            }
        }
        return total;
    }

    public static List<Appliance> getPluggedInAppliances(List<Appliance> appliances) {
        List<Appliance> result = new ArrayList<>();
        for (Appliance appliance : appliances) {
            if (appliance.isPluggedIn()) {
                result.add(appliance);
            }
        }
        return result;
    }
}