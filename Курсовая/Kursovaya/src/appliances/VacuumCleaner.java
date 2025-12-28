package appliances;

public class VacuumCleaner extends Appliance {
    private String bagType;
    private int noiseLevel;

    public VacuumCleaner(String name, int powerConsumption, String bagType, int noiseLevel) {
        super(name, powerConsumption);
        this.bagType = bagType == null ? "стандартный" : bagType;
        if (noiseLevel < 0) {
            throw new IllegalArgumentException("Уровень шума не может быть отрицательным");
        }
        this.noiseLevel = noiseLevel;
    }

    @Override
    public String getDescription() {
        return String.format("Пылесос с %s мешком, %d дБ", bagType, noiseLevel);
    }

    @Override
    public String toFileString() {
        return String.format("VacuumCleaner|%s|%d|%s|%d",
                getName(),
                getPowerConsumption(),
                bagType,
                noiseLevel);
    }

    public String getBagType() {
        return bagType;
    }

    public int getNoiseLevel() {
        return noiseLevel;
    }

    @Override
    public String toString() {
        return super.toString() + " - " + getDescription();
    }
}