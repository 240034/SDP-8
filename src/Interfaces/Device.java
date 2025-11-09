package Interfaces;

public interface Device {
    String getName();
    void accept(DeviceVisitor visitor);
}