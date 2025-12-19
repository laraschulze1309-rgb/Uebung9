package h2;

public class H2_main {

    public static void main(String[] args) {
      
        Bus busA = new Bus();
        Bus busB = new Bus();

        Passenger anna = new Passenger("Anna", 2, true);
        Passenger ben = new Passenger("Ben", 1, true);
        Passenger clara = new Passenger("Clara", 3, false);

        busA.enterBus(anna);
        busA.enterBus(ben);
        busA.enterBus(clara);

        busA.transferPassengers(busB, new String[]{"Anna", "Clara"});
    }
}
