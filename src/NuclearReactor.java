public class NuclearReactor {
    private double tepelnyVykon;
    private Boolean vyzadujeTezkouVodu;

    public NuclearReactor(double tepelnyVykon, Boolean vyzadujeTezkouVodu) {
        this.tepelnyVykon = tepelnyVykon;
        this.vyzadujeTezkouVodu = vyzadujeTezkouVodu;
    }

    public double getTepelnyVykon() {
        return tepelnyVykon;
    }

    public void setTepelnyVykon(double tepelnyVykon) {
        this.tepelnyVykon = tepelnyVykon;
    }

    public Boolean getVyzadujeTezkouVodu() {
        return vyzadujeTezkouVodu;
    }

    public void setVyzadujeTezkouVodu(Boolean vyzadujeTezkouVodu) {
        this.vyzadujeTezkouVodu = vyzadujeTezkouVodu;
    }

    public String toString() {
        return "Jaderny reaktor [Tepelny vykon: " + tepelnyVykon + " MW, Vyzaduje tezkou vodu: " + (vyzadujeTezkouVodu ? "Ano" : "Ne") + "]";
    }
}
