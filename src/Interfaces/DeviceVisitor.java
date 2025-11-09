package Interfaces;

public interface DeviceVisitor {
    void visit(Light light);
    void visit(Thermostat thermostat);
    void visit(SecurityCamera camera);