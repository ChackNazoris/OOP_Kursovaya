package appliances;

public abstract class Appliance implements Comparable<Appliance> {
    private String name;
    private int powerConsumption;
    private boolean isPluggedIn;

    public Appliance(String name, int powerConsumption) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Название прибора не может быть пустым");
        }
        if (powerConsumption <= 0) {
            throw new IllegalArgumentException("Мощность должна быть положительной");
        }

        this.name = name.trim();
        this.powerConsumption = powerConsumption;
        this.isPluggedIn = false;
    }

    public String getName() {
        return name;
    }

    public int getPowerConsumption() {
        return powerConsumption;
    }

    public boolean isPluggedIn() {
        return isPluggedIn;
    }

    public void plugIn() {
        if (!isPluggedIn) {
            isPluggedIn = true;
        }
    }

    public void unplug() {
        if (isPluggedIn) {
            isPluggedIn = false;
        }
    }

    public abstract String getDescription();
    public abstract String toFileString();

    @Override
    public int compareTo(Appliance other) {
        return Integer.compare(this.powerConsumption, other.powerConsumption);
    }

    @Override
    public String toString() {
        return String.format("%s (%d Вт) - %s",
                name,
                powerConsumption,
                isPluggedIn ? "включен" : "выключен"
        );
    }
}