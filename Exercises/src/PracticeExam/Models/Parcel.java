package PracticeExam.Models;

public class Parcel {
    private ParcelType type;
    private String name;
    private double size;

    public Parcel(ParcelType type, String name, double size) {
        if (type == null || name == null) {
            throw new NullPointerException("Arguments cannot be null");
        } else if (size <= 0) {
            throw new IllegalArgumentException("Size has to be above 0");
        }
        this.type = type;
        this.name = name;
        this.size = size;

    }

    public ParcelType getType() { return this.type; }
    public String getName() { return this.name; }
    public double getSize() { return this.size; }

    @Override
    public String toString() {
        return String.format("Parcel type: %s\nParcel name: %s\nParcel size: %f", type.toString(), name, size);
    }
}
