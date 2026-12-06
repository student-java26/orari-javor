import java.util.Scanner;

public class Orarijavor {

    public static void main(String[] args) {

        String[] ditet = {"E hene", "E marte", "E merkure", "E enjte", "E premte"};

        String[] oret = {"09:00", "10:00", "11:00", "12:00", "13:00",
                         "14:00", "15:00", "16:00", "17:00", "18:00",
                         "19:00", "20:00", "21:00", "22:00", "23:00"};

        String[][] orari = {
            {"Mesim", "Mesim", "Mesim", "Pushim", "Ushtrime", "Ushtrime", "Pushim", "Lexim", "Sport", "Sport", "Darke", "Argetim", "Argetim", "Lexim", "Pushim"},
            {"Mesim", "Mesim", "Ushtrime", "Pushim", "Mesim", "Mesim", "Pushim", "Lexim", "Ushtrime", "Ushtrime", "Darke", "Argetim", "Pushim", "Lexim", "Pushim"},
            {"Mesim", "Mesim", "Mesim", "Pushim", "Ushtrime", "Lexim", "Pushim", "Sport", "Sport", "Pushim", "Darke", "Argetim", "Argetim", "Pushim", "Pushim"},
            {"Mesim", "Mesim", "Ushtrime", "Pushim", "Mesim", "Ushtrime", "Pushim", "Lexim", "Lexim", "Sport", "Darke", "Argetim", "Lexim", "Pushim", "Pushim"},
            {"Mesim", "Mesim", "Pushim", "Pushim", "Ushtrime", "Lexim", "Pushim", "Argetim", "Argetim", "Argetim", "Darke", "Argetim", "Argetim", "Pushim", "Pushim"}
        };

        Scanner input = new Scanner(System.in);
        int zgjedhja = -1;

        while (zgjedhja != 0) {

            System.out.println(" ORARI IM JAVOR ");
            System.out.println("1 - E hene");
            System.out.println("2 - E marte");
            System.out.println("3 - E merkure");
            System.out.println("4 - E enjte");
            System.out.println("5 - E premte");
            System.out.println("6 - Gjithe java");
            System.out.println("0 - Dil");
            System.out.print("Zgjidh nje opsion: ");
            zgjedhja = input.nextInt();
            System.out.println();

            if (zgjedhja >= 1 && zgjedhja <= 5) {
                int d = zgjedhja - 1;
                System.out.println(ditet[d]);
                for (int i = 0; i < oret.length; i++) {
                    System.out.println("  " + oret[i] + " - " + orari[d][i]);
                }
            } else if (zgjedhja == 6) {
                for (int d = 0; d < 5; d++) {
                    System.out.println(ditet[d]);
                    for (int i = 0; i < oret.length; i++) {
                        System.out.println("  " + oret[i] + " - " + orari[d][i]);
                    }
                    System.out.println();
                }
            } else if (zgjedhja == 0) {
                System.out.println("Mirupafshim!");
            } else {
                System.out.println("Opsion i pavlefshem, provo perseri.");
            }

            System.out.println();
        }

        input.close();
    }
}