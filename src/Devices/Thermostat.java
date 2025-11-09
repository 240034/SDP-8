package Devices;

import Interfaces.Device;
import Interfaces.DeviceVisitor;

public class Thermostat implements Device {
    private final String name;
    private double temperature;

    public Thermostat(String name, double temperature) {
        this.name = name;
        this.temperature = temperature;
    }

    public String getName() { return name; }
    public double getTemperature() { return temperature; }

    @Override
    public void accept(DeviceVisitor visitor) {
        visitor.visit(this);
    }
}
