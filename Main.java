
public class Main {

    public static void main(String[] args) {

        String[][] aktivitetet = {

            {"08:00 - 12:00  Mesimi",
             "12:00 - 13:00  Pushimi",
             "14:00 - 16:00  Leximi"},

            {"08:00 - 12:00  Mesimi",
             "13:00 - 14:00  Dreka",
             "16:00 - 18:00  Argetimi"},

            {"09:00 - 12:00  Mesimi",
             "13:00 - 15:00  Ushtrimet",
             "17:00 - 18:00  Pushimi"},

            {"08:00 - 12:00  Mesimi",
             "13:00 - 15:00  Leximi",
             "17:00 - 19:00  Koha e lire"},

            {"09:00 - 12:00  Mesimi",
             "13:00 - 14:00  Pushimi",
             "15:00 - 17:00  Ushtrimet"},

            {"10:00 - 12:00  Leximi",
             "13:00 - 16:00  Argetimi",
             "17:00 - 19:00  Koha e lire"},

            {"10:00 - 12:00  Pushimi",
             "13:00 - 15:00  Argetimi",
             "16:00 - 18:00  Pergatitja per javen"}
        };

        OrariJavor orariIm =
                new OrariJavor(aktivitetet);

        orariIm.shfaqOrarin();
    }
}
