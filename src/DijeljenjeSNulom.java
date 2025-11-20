public class DijeljenjeSNulom {
    public static void main(String[] args) {
        int x = 10;
        int y = 0;
        try {
            int rezultat = x / y;
            System.out.println(rezultat);
        } catch (Throwable e) {
            //Ispisivanje crvenom bojom s System.err umjesto System.out
            System.err.println("Iznimka :" + e.getMessage());
        } finally {
            //Ispiše se u svakom slučaju
            System.out.println("Kalkulacija gotova!!!");
        }
    }
}
