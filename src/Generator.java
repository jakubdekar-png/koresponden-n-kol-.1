public class Generator {
    private double elektrickyVykon;
    private int pocetTurbinovychLopatek;

    public Generator(double elektrickyVykon, int pocetTurbinovychLopatek) {
        this.elektrickyVykon = elektrickyVykon;
        this.pocetTurbinovychLopatek = pocetTurbinovychLopatek;
    }

    public double getElektrickyVykon() {
        return elektrickyVykon;
    }

    public void setElektrickyVykon(double elektrickyVykon) {
        this.elektrickyVykon = elektrickyVykon;
    }

    public int getPocetTurbinovychLopatek() {
        return pocetTurbinovychLopatek;
    }

    public void setPocetTurbinovychLopatek(int pocetTurbinovychLopatek) {
        this.pocetTurbinovychLopatek = pocetTurbinovychLopatek;
    }

    public String toString() {
        return "Generator [Elektricky vykon: " + elektrickyVykon + " MW, Pocet turbinovych lopatek: " + pocetTurbinovychLopatek + "]";
    }
}
