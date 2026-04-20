
public class AssemblyDirector {

    private VehicleBuilder builder;

    public void setBuilder(VehicleBuilder builder) {
        this.builder = builder;
    }

    public Vehicle construct() {
        if (builder == null) {
            throw new IllegalStateException(
                "Nenhum VehicleBuilder configurado. Chame setBuilder() antes de construct().");
        }

        builder.createNewVehicle();
        builder.buildType();
        builder.buildMotor();
        builder.buildTransmission();
        builder.paintVehicle();
        builder.buildWheels();

        return builder.getVehicle();
    }
}
