public class ObradaViseIznimki {
    public static void main(String[] args) {
        int broj = 0;
        String unos = "1234";
        int[] polje = {1, 2, 3};
        try {
            //1 .greška -pogrešan unos broja
            broj = Integer.parseInt(unos);
            // 2.greška -pristup nepostoječćem indexu
            broj = polje[0];
            //3 .greška -dijeljenje s 0
            broj = broj / 0;
        } catch (NumberFormatException e) {
            System.err.println("Pogrešan unos broja -unesen znak!");
        } catch (ArrayIndexOutOfBoundsException ex) {
            System.err.println("Nepostojeći index u polju!!");
        } catch (Exception en) {
            System.err.println("Pokrivam sve ostale Iznimke!!");

        }
        System.out.println("Kraj programa:" + broj);
    }
}
