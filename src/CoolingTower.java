public class CoolingTower {
    private double vyska;
    private double prumer;

    public CoolingTower(double vyska, double prumer) {
        this.vyska = vyska;
        this.prumer = prumer;
    }

    public double getVyska() {
        return vyska;
    }

    public void setVyska(double vyska) {
        this.vyska = vyska;
    }

    public double getPrumer() {
        return prumer;
    }

    public void setPrumer(double prumer) {
        this.prumer = prumer;
    }

    public String toString() {
        return "Chladici vez [Vyska: " + vyska + " m, Prumer: " + prumer + " m]";
    }
}
