// Scritto con l'aiuto di un assistente IA: ChatGPT GPT-6
package forza4;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

/** Una partita di Forza 4 fra una persona e un computer. */
public class Forza4ControComputer {

    private interface Computer {
        int scegli(Forza4 partita);
    }

    private static class PrimaColonna implements Computer {
        @Override
        public int scegli(Forza4 partita) {
            for (int c = 0; c < Forza4.COLONNE; c++) {
                if (partita.isValida(c)) return c;
            }
            throw new IllegalStateException("nessuna colonna valida");
        }
    }

    private static class ACaso implements Computer {
        private final Random caso = new Random();

        @Override
        public int scegli(Forza4 partita) {
            List<Integer> valide = new ArrayList<>();
            for (int c = 0; c < Forza4.COLONNE; c++) {
                if (partita.isValida(c)) valide.add(c);
            }
            return valide.get(caso.nextInt(valide.size()));
        }
    }

    public static void main(String[] args) {
        Scanner tastiera = new Scanner(System.in);
        System.out.println("Scegli il computer: 1) prima colonna libera  2) a caso");
        int scelta = tastiera.nextInt();
        while (scelta != 1 && scelta != 2) {
            System.out.println("Scelta non valida. Inserisci 1 o 2:");
            scelta = tastiera.nextInt();
        }
        Computer computer = scelta == 1 ? new PrimaColonna() : new ACaso();
        Forza4 partita = new Forza4();
        List<String> cronaca = new ArrayList<>();

        while (!partita.isFinita()) {
            stampa(partita);
            int colonna;
            if (partita.getTurno() == Disco.ROSSO) {
                System.out.print("Tocca a te (ROSSO), colonna da 0 a 6: ");
                colonna = tastiera.nextInt();
                if (!partita.isValida(colonna)) {
                    System.out.println("Colonna non valida, riprova.");
                    continue;
                }
            } else {
                colonna = computer.scegli(partita);
                System.out.println("Il computer (GIALLO) sceglie la colonna " + colonna + ".");
            }
            Disco giocatore = partita.getTurno();
            partita.gioca(colonna);
            cronaca.add(giocatore + " in colonna " + colonna);
        }

        stampa(partita);
        System.out.println(partita.getVincitore() == null ? "Partita pari." : "Ha vinto " + partita.getVincitore() + ".");
        System.out.println("Cronaca della partita:");
        for (String mossa : cronaca) System.out.println(mossa);
    }

    private static void stampa(Forza4 partita) {
        System.out.println();
        for (int r = Forza4.RIGHE - 1; r >= 0; r--) {
            StringBuilder riga = new StringBuilder("|");
            for (int c = 0; c < Forza4.COLONNE; c++) {
                Disco d = partita.get(r, c);
                riga.append(d == null ? " . " : d == Disco.ROSSO ? " R " : " G ");
            }
            System.out.println(riga.append("|"));
        }
        System.out.println("  0  1  2  3  4  5  6");
    }
}
