package Visitor;

import Interfaces.DeviceVisitor;
import Interfaces.Device;

public class EnergyReportVisitor implements DeviceVisitor {
    @Override
    public void visit(Light light) {
        double energy = light.isOn() ? light.getBrightness() * 0.05 : 0;
        System.out.println(light.getName() + " uses " + energy + "W");
    }

    @Override
    public void visit(Thermostat thermostat) {
        System.out.println(thermostat.getName() + " maintains " + thermostat.getTemperature() + "°C");
    }

    @Override
    public void visit(SecurityCamera camera) {
        double energy = camera.isRecording() ? 5.0 : 1.0;
        System.out.println(camera.getName() + " uses " + energy + "W");
    }
}