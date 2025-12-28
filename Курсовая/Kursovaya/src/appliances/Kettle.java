package appliances;

public class Kettle extends Appliance {
    private double capacity;
    private boolean automaticShutoff;

    public Kettle(String name, int powerConsumption, double capacity, boolean automaticShutoff) {
        super(name, powerConsumption);
        if (capacity <= 0) {
            throw new IllegalArgumentException("Емкость должна быть положительной");
        }
        this.capacity = capacity;
        this.automaticShutoff = automaticShutoff;
    }

    @Override
    public String getDescription() {
        return String.format("Чайник %.1f л%s",
                capacity,
                automaticShutoff ? " с автоотключением" : ""
        );
    }

    @Override
    public String toFileString() {
        // Используем точку для сохранения, чтобы избежать проблем с парсингом
        return String.format("Kettle|%s|%d|%.1f|%d",
                getName(),
                getPowerConsumption(),
                capacity,
                automaticShutoff ? 1 : 0).replace(',', '.');
    }

    public double getCapacity() {
        return capacity;
    }

    public boolean hasAutomaticShutoff() {
        return automaticShutoff;
    }

    @Override
    public String toString() {
        return super.toString() + " - " + getDescription();
    }
}