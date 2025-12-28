package appliances;

public class Refrigerator extends Appliance {
    private int volume;
    private boolean hasFreezer;

    public Refrigerator(String name, int powerConsumption, int volume, boolean hasFreezer) {
        super(name, powerConsumption);
        if (volume <= 0) {
            throw new IllegalArgumentException("Объем должен быть положительным");
        }
        this.volume = volume;
        this.hasFreezer = hasFreezer;
    }

    @Override
    public String getDescription() {
        return String.format("Холодильник %d л%s",
                volume,
                hasFreezer ? " с морозилкой" : " без морозилки"
        );
    }

    @Override
    public String toFileString() {
        return String.format("Refrigerator|%s|%d|%d|%d",
                getName(),
                getPowerConsumption(),
                volume,
                hasFreezer ? 1 : 0);
    }

    public int getVolume() {
        return volume;
    }

    public boolean hasFreezer() {
        return hasFreezer;
    }

    @Override
    public String toString() {
        return super.toString() + " - " + getDescription();
    }
}