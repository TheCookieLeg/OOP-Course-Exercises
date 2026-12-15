package PracticeExam.Models;

public class Locker {
    private String name;
    private String stationName;
    private double capacity;

    public Locker(String name, String stationName, double capacity) {
        this.name = name;
        this.stationName = stationName;
        this.capacity = capacity;
    }

    public String getName() { return this.name; }
    public String getStationName() { return this.stationName; }
    public double getCapacity() { return this.capacity; }

    @Override
    public String toString() {
        return String.format("Locker name: %s\nStation name: %s\nCapacity: %f", name, stationName, capacity);
    }
}
