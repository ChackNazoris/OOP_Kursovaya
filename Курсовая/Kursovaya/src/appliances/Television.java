package appliances;

public class Television extends Appliance {
    private int screenSize;
    private String resolution;

    public Television(String name, int powerConsumption, int screenSize, String resolution) {
        super(name, powerConsumption);
        if (screenSize <= 0) {
            throw new IllegalArgumentException("Размер экрана должен быть положительным");
        }
        this.screenSize = screenSize;
        this.resolution = resolution == null ? "Unknown" : resolution;
    }

    @Override
    public String getDescription() {
        return String.format("Телевизор %d\" (%s)", screenSize, resolution);
    }

    @Override
    public String toFileString() {
        return String.format("Television|%s|%d|%d|%s",
                getName(),
                getPowerConsumption(),
                screenSize,
                resolution);
    }

    public int getScreenSize() {
        return screenSize;
    }

    public String getResolution() {
        return resolution;
    }

    @Override
    public String toString() {
        return super.toString() + " - " + getDescription();
    }
}