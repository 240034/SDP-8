import java.util.List;

import java.util.List;

import Interfaces.Device;
import Interfaces.DeviceVisitor;
import Devices.Light;
import Devices.Thermostat;
import Devices.SecurityCamera;
import Visitor.DiagnosticsVisitor;
import Visitor.EnergyReportVisitor;


public class Main {
    public static void main(String[] args) {
        List<Device> devices = List.of(
                new Light("Living Room Light", true, 80),
                new Thermostat("Bedroom Thermostat", 22.5),
                new SecurityCamera("Entrance Camera", true)
        );

        DeviceVisitor diagnostics = new DiagnosticsVisitor();
        DeviceVisitor energyReport = new EnergyReportVisitor();

        System.out.println("--- Diagnostics ---");
        devices.forEach(device -> device.accept(diagnostics));

        System.out.println("\n--- Energy Report ---");
        devices.forEach(device -> device.accept(energyReport));
    }
}