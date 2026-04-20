
public class MotorcycleBuilder extends VehicleBuilder {

    @Override
    public void buildType() {
        vehicle.setType("Moto");
    }

    @Override
    public void buildMotor() {
        vehicle.setMotor("Monocilíndrico 160cc refrigerado a ar, 15cv");
    }

    @Override
    public void buildTransmission() {
        vehicle.setTransmission("Manual, 5 marchas com embreagem a cabo");
    }

    @Override
    public void paintVehicle() {
        vehicle.setColor("Vermelho fosco (pintura em pó sobre tanque metálico)");
    }

    @Override
    public void buildWheels() {
        vehicle.setWheels("2 rodas aro 17 de liga leve, pneus 80/100 (diant.) e 100/80 (tras.)");
    }
}
