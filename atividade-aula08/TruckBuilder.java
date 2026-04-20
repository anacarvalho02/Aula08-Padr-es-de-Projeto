
public class TruckBuilder extends VehicleBuilder {

    @Override
    public void buildType() {
        vehicle.setType("Caminhão");
    }

    @Override
    public void buildMotor() {
        vehicle.setMotor("Diesel 13L turbo, 540cv, 6 cilindros em linha");
    }

    @Override
    public void buildTransmission() {
        vehicle.setTransmission("Automatizada I-Shift, 12 marchas");
    }

    @Override
    public void paintVehicle() {
        vehicle.setColor("Branco poliuretano (pintura industrial alta resistência)");
    }

    @Override
    public void buildWheels() {
        vehicle.setWheels("10 rodas aro 22,5, pneus 295/80 R22.5 (configuração 6x4)");
    }
}
