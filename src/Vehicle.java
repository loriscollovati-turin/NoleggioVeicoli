public class Vehicle {
    private String marca;
    private String modello;
    private int anno;
    private double tariffa;

    public Vehicle(String marca, String modello, int anno, double tariffa) {
        this.marca = marca;
        this.modello = modello;
        this.anno = anno;
        this.tariffa = tariffa;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModello() {
        return modello;
    }

    public void setModello(String modello) {
        this.modello = modello;
    }

    public int getAnno() {
        return anno;
    }

    public void setAnno(int anno) {
        this.anno = anno;
    }

    public double getTariffa() {
        return tariffa;
    }

    public void setTariffa(double tariffa) {
        this.tariffa = tariffa;
    }

    public void mostraVeicolo(){
        System.out.println("Marca: " + marca + " Modello: " + modello + " Anno: " + anno + " Tariffa: " + tariffa);
    }
}
