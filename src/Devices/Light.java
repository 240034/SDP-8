package Devices;

import Interfaces.Device;
import Interfaces.DeviceVisitor;

public class Light implements Device {
    private final String name;
    private boolean isOn;
    private int brightness;

    public Light(String name, boolean isOn, int brightness) {
        this.name = name;
        this.isOn = isOn;
        this.brightness = brightness;
    }

    public String getName() { return name; }
    public boolean isOn() { return isOn; }
    public int getBrightness() { return brightness; }

    @Override
    public void accept(DeviceVisitor visitor) {
        visitor.visit(this);
    }
}
