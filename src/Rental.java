public class Rental {
    private int idRental;
    private Vehicle vehicle;
    private int days;

    private static int idStatic = 0;


    public Rental() {
    }

    public Rental(Vehicle vehicle, int days) {
        this.vehicle = vehicle;
        this.days = days;
        idStatic = idStatic + 1;
        idRental = idStatic;
    }

    public int getIdRental() {
        return idRental;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public void setVehicle(Vehicle vehicle) {
        this.vehicle = vehicle;
    }

    public int getDays() {
        return days;
    }

    public void setDays(int days) {
        this.days = days;
    }

    public double getPrice() {
        double price = days * vehicle.getTariffa();
        return price;
    }

    public void mostraNoleggio(){
        System.out.println("Id Noleggio: " + idRental );
        System.out.println("Veicolo: ");
        vehicle.mostraVeicolo();
        System.out.println("Giorni noleggio: " + days );
    }
}
