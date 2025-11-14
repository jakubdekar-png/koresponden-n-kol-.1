public class App {
    public static void main(String[] args) throws Exception {


          CoolingTower chladiciVez1 = new CoolingTower(155.0, 126.0);
        Generator generator1 = new Generator(1000.0, 48);
        NuclearReactor reaktor1 = new NuclearReactor(3000.0, false);
        
         NuclearPowerPlant elektrarna1 = new NuclearPowerPlant("Jaderna elektrarna Temelin","Nachazi se v jiznich Cechach. Sklada se ze dvou reaktoru typu VVER-1000.",chladiciVez1,generator1,reaktor1);

        CoolingTower chladiciVez2 = new CoolingTower(125.0, 100.0);
        Generator generator2 = new Generator(500.0, 36);
        NuclearReactor reaktor2 = new NuclearReactor(1375.0, false);
        
        NuclearPowerPlant elektrarna2 = new NuclearPowerPlant("Jaderna elektrarna Dukovany","Nachazi se na jizni Morave. Provozuje ctyri reaktory typu VVER-440.",chladiciVez2, generator2,reaktor2);

        // Vypis informaci o jadernych elektrarnach
        System.out.println("Informace o jaderne elektrarne 1: " + elektrarna1.toString());
        System.out.println("Informace o jaderne elektrarne 2: " + elektrarna2.toString());
    }
}
