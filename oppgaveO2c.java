import java.util.Scanner;

public class oppgaveO2c {
    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);

        for (int n = 1; n <=10; n++) {
            System.out.print("din poengsum: ");
            int poeng = in.nextInt();


            if (poeng > 100 || poeng < 0) {
                System.out.print("Ugyldig poengsum. Skriv inn ny poengsum: ");
                poeng = in.nextInt();
                System.out.println();
                System.out.println("din poengsum: " + poeng);

            }



            if (poeng <= 100 && poeng >= 90) {
                poeng = 1;
            } else if (poeng < 90 && poeng >= 80) {
                poeng = 2;
            } else if (poeng < 80 && poeng >= 60) {
                poeng = 3;
            } else if (poeng < 60 && poeng >= 50) {
                poeng = 4;
            } else if (poeng < 50 && poeng >= 40) {
                poeng = 5;
            } else if (poeng < 40) {
                poeng = 6;
            }

            switch (poeng) {
                case 1:
                    System.out.println("karakter A");
                    System.out.println();
                    break;
                case 2:
                    System.out.println("karakter B");
                    System.out.println();
                    break;
                case 3:
                    System.out.println("karakter C");
                    System.out.println();
                    break;
                case 4:
                    System.out.println("karakter D");
                    System.out.println();
                    break;
                case 5:
                    System.out.println("karakter E");
                    System.out.println();
                    break;
                case 6:
                    System.out.println("karakter F");
                    System.out.println();
                    break;
                default:
                    System.out.println("Ugyldig poengsum.");
                    System.out.println();
            }
        }

        in.close();

    }

}