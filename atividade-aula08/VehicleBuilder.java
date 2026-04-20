
public abstract class VehicleBuilder {

    protected Vehicle vehicle;

    /** Reinicia o builder para uma nova montagem. Chamado pelo Director. */
    public void createNewVehicle() {
        this.vehicle = new Vehicle();
    }

    /** Entrega o produto final. */
    public Vehicle getVehicle() {
        return vehicle;
    }

    // Passos de construção — implementados pelos ConcreteBuilders.
    public abstract void buildType();
    public abstract void buildMotor();
    public abstract void buildTransmission();
    public abstract void paintVehicle();
    public abstract void buildWheels();
}
