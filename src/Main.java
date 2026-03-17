

void main() {
    RentalSystem sistema = new RentalSystem();

    // Aggiunta di veicoli

    sistema.aggiungiVeicolo(new Vehicle("Fiat", "Panda", 2020, 30.0));

    sistema.aggiungiVeicolo(new Vehicle("Ford", "Focus", 2021, 40.0));

    sistema.aggiungiVeicolo(new Vehicle("BMW", "X3", 2022, 80.0));

    System.out.println("Veicoli disponibili:");

    sistema.mostraVeicoliDisponibili();

    // Simulazione di noleggio

    sistema.noleggiaVeicolo("Panda", 3);

    sistema.noleggiaVeicolo("Focus", 5);

    System.out.println("Noleggi attivi:");

    sistema.mostraNoleggiAttivi();

    // Restituzione di un veicolo

    sistema.restituisciVeicolo(1);

    System.out.println("Dopo la restituzione:");

    sistema.mostraVeicoliDisponibili();

    sistema.mostraNoleggiAttivi();

}


