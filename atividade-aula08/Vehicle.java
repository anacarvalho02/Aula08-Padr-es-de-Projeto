
public class Vehicle {

    private String type;
    private String motor;
    private String transmission;
    private String color;
    private String wheels;

    // Getters
    public String getType()         { return type; }
    public String getMotor()        { return motor; }
    public String getTransmission() { return transmission; }
    public String getColor()        { return color; }
    public String getWheels()       { return wheels; }

    // Setters (visibilidade package-private evitaria uso indevido pelo cliente,
    // mas mantemos public para simplicidade didática).
    public void setType(String type)                 { this.type = type; }
    public void setMotor(String motor)               { this.motor = motor; }
    public void setTransmission(String transmission) { this.transmission = transmission; }
    public void setColor(String color)               { this.color = color; }
    public void setWheels(String wheels)             { this.wheels = wheels; }

    @Override
    public String toString() {
        return String.format(
            "=== %s ===%n" +
            "  Motor........: %s%n" +
            "  Transmissão..: %s%n" +
            "  Cor..........: %s%n" +
            "  Rodas........: %s",
            type, motor, transmission, color, wheels
        );
    }
}
