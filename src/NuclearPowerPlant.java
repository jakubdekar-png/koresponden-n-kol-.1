public class NuclearPowerPlant {
    private String jmeno;
    private String popis;
    private CoolingTower chladiciVez;
    private Generator generator;
    private NuclearReactor reaktor;

    public NuclearPowerPlant(String jmeno, String popis, CoolingTower chladiciVez,Generator generator, NuclearReactor reaktor) {
        this.jmeno = jmeno;
        this.popis = popis;
        this.chladiciVez = chladiciVez;
        this.generator = generator;
        this.reaktor = reaktor;
    }

    public String getJmeno() {
        return jmeno;
    }

    public void setJmeno(String jmeno) {
        this.jmeno = jmeno;
    }

    public String getPopis() {
        return popis;
    }

    public void setPopis(String popis) {
        this.popis = popis;
    }

    public CoolingTower getChladiciVez() {
        return chladiciVez;
    }

    public void setChladiciVez(CoolingTower chladiciVez) {
        this.chladiciVez = chladiciVez;
    }

    public Generator getGenerator() {
        return generator;
    }

    public void setGenerator(Generator generator) {
        this.generator = generator;
    }

    public NuclearReactor getReaktor() {
        return reaktor;
    }

    public void setReaktor(NuclearReactor reaktor) {
        this.reaktor = reaktor;
    }

    public String toString() {
        return jmeno + ", " + popis + ", " + chladiciVez + ", " + generator + ", " + reaktor;
    }

}
