import static javax.swing.JOptionPane.*;
import static java.lang.Double.*;


public class oppgaveO1a {
    public static void main(String[] args) {


        String rTxt = showInputDialog("Skriv inn bruttoinntekten din");
        double inntekt = parseDouble(rTxt);

        double trinnskatt = 0;

        int trinn;
        if (inntekt < 217400) {
            trinn = 0;
        } else if (inntekt <= 217401) {
            trinn = 1;
        } else if (inntekt <= 306501) {
            trinn = 2;
        } else if (inntekt <= 697151) {
            trinn = 3;
        } else if (inntekt <= 942401) {
            trinn = 4;
        } else {
            trinn = 5;
        }


        switch (trinn) {
            case 0:
                System.out.println("Ingen skatt");
                break;
            case 1:
                System.out.println("Skattetrinn 1: 1.7% skatt");
                break;
            case 2:
                System.out.println("Skattetrinn 2: 4.0% skatt");
                break;
            case 3:
                System.out.println("Skattetrinn 3: 13.7% skatt");
                break;
            case 4:
                System.out.println("Skattetrinn 4: 16.7% skatt");
                break;
            default:
                System.out.println("Skattetrinn 5: 17.7% skatt");
                break;

        }



    }
}