package Devices;

import Interfaces.Device;
import Interfaces.DeviceVisitor;

public class SecurityCamera implements Device {
    private final String name;
    private boolean recording;

    public SecurityCamera(String name, boolean recording) {
        this.name = name;
        this.recording = recording;
    }

    public String getName() { return name; }
    public boolean isRecording() { return recording; }

    @Override
    public void accept(DeviceVisitor visitor) {
        visitor.visit(this);
    }
}