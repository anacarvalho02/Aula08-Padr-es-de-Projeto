
public class Main {

    public static void main(String[] args) {
        AssemblyDirector director = new AssemblyDirector();

        VehicleBuilder[] builders = {
            new CarBuilder(),
            new TruckBuilder(),
            new MotorcycleBuilder()
        };

        for (VehicleBuilder builder : builders) {
            director.setBuilder(builder);
            Vehicle v = director.construct();
            System.out.println(v);
            System.out.println();
        }
    }
}
