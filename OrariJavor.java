
public class OrariJavor {

    private String[][] orari;

    public OrariJavor(String[][] orari) {
        this.orari = orari;
    }

    public void shfaqOrarin() {

        String[] ditet = {
            "E Hene", "E Marte", "E Merkure",
            "E Enjte", "E Premte", "E Shtune", "E Djele"
        };

        System.out.println("===== ORARI PERSONAL JAVOR =====");

        for (int i = 0; i < ditet.length; i++) {

            System.out.println("\n" + ditet[i] + ":");

            for (int j = 0; j < orari[i].length; j++) {
                System.out.println(orari[i][j]);
            }
        }
    }
}
