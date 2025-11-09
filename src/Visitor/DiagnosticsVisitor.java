package Visitor;

import Interfaces.DeviceVisitor;
import Interfaces.Device;

public class DiagnosticsVisitor implements DeviceVisitor {
    @Override
    public void visit(Light light) {
        System.out.println("Checking light: " + light.getName());
        System.out.println("Status: " + (light.isOn() ? "On" : "Off"));
    }

    @Override
    public void visit(Thermostat thermostat) {
        System.out.println("Checking thermostat: " + thermostat.getName());
        System.out.println("Current temperature: " + thermostat.getTemperature());
    }

    @Override
    public void visit(SecurityCamera camera) {
        System.out.println("Checking camera: " + camera.getName());
        System.out.println("Recording: " + (camera.isRecording() ? "Yes" : "No"));
    }
}