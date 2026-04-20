
public class CarBuilder extends VehicleBuilder {

    @Override
    public void buildType() {
        vehicle.setType("Carro");
    }

    @Override
    public void buildMotor() {
        vehicle.setMotor("1.6 Flex 120cv, 4 cilindros em linha");
    }

    @Override
    public void buildTransmission() {
        vehicle.setTransmission("Automática CVT, 7 marchas simuladas");
    }

    @Override
    public void paintVehicle() {
        vehicle.setColor("Prata metálico (pintura bicamada com verniz UV)");
    }

    @Override
    public void buildWheels() {
        vehicle.setWheels("4 rodas aro 17, pneus 205/55 R17");
    }
}
