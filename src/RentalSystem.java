import java.util.ArrayList;

public class RentalSystem {
    ArrayList<Vehicle> vehicles;
    ArrayList<Rental> rentals;

    public RentalSystem() {
        this.vehicles = new ArrayList<>();
        this.rentals = new ArrayList<>();
    }

    public RentalSystem(ArrayList<Vehicle> vehicles, ArrayList<Rental> rentals) {
        this.vehicles = vehicles;
        this.rentals = rentals;
    }

    public void aggiungiVeicolo(Vehicle addV) {
        vehicles.add(addV);
    }

    public void noleggiaVeicolo(String newModello, int daysRental) {
        for (Vehicle vehicle1 : vehicles){
            if (newModello == vehicle1.getModello()) {
                Rental newRental = new Rental(vehicle1, daysRental);
                rentals.add(newRental);
            }
        }
    }

    public void mostraNoleggiAttivi(){
        for (Rental rental1 : rentals) {
            rental1.mostraNoleggio();
        };
    }

    public void mostraVeicoli(){
        for (Vehicle vehicle1 : vehicles){
            vehicle1.mostraVeicolo();
        }
    }

    public ArrayList<Vehicle> veicoliDiponiobili(){
        ArrayList<Vehicle> veicoliDiponiobili = vehicles;
        for (Rental rental1 : rentals) {
            veicoliDiponiobili.remove(rental1.getVehicle());
        }
        return veicoliDiponiobili;
    }

    public void mostraVeicoliDisponibili(){
        ArrayList<Vehicle> veicoliDiponiobili = vehicles;
        for (Rental rental1 : rentals) {
            veicoliDiponiobili.remove(rental1.getVehicle());
        }
        for (Vehicle vehicle1 : veicoliDiponiobili){
            vehicle1.mostraVeicolo();
        }
    }

    public void restituisciVeicolo(int id){
        for (Rental rental1 : rentals){
            if (rental1.getIdRental() == id) {
                rentals.remove(rental1);
            }
        }
    }


}

