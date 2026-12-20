// Scritto con l'aiuto di un assistente IA: ChatGPT GPT-6
// Forza 4 — Programmazione Orientata agli Oggetti e Laboratorio, Udine, a.a. 2026-27
package forza4;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

/**
 * I vostri test: almeno cinque, scritti da voi PRIMA del codice di Forza4, partendo dal contratto
 * nei commenti di Forza4 (prepara, chiama, controlla).
 *
 * Sopra ogni test, una riga di commento, da sola, che comincia con «// Perché:» e dice quale errore
 * troverebbe nel codice di Forza4. La forma:
 *
 *     // Perché: un codice che … farebbe … invece di …
 *     @Test
 *     void unNomeCheDiceIlCaso() {
 *         Forza4 p = new Forza4();          // prepara
 *         …                                 // chiama
 *         assertEquals(…, …);               // controlla
 *     }
 *
 * Non copiate i test di Forza4Test: scrivete i vostri.
 *
 * Questo file è vostro: i test ufficiali non lo toccano. ConsegnaTest controlla che qui dentro ci
 * siano almeno cinque test, ognuno con il suo «Perché:».
 */
class MieiTest {

    /**
     * Un aiuto, se vi serve: gioca le colonne date, una dopo l'altra (comincia ROSSO), in una
     * partita nuova. Per esempio: Forza4 p = giocaTutte(new int[] {0, 0, 1});
     */
    private static Forza4 giocaTutte(int[] colonne) {
        Forza4 p = new Forza4();
        for (int c : colonne) {
            p.gioca(c);
        }
        return p;
    }


    // Perché: un codice che assegna il primo turno a GIALLO viola la regola 1.
    @Test
    void cominciaRosso() {
        Forza4 p = new Forza4();
        assertEquals(Disco.ROSSO, p.getTurno());
    }

    // Perché: un codice che fa cadere il disco nella riga sbagliata viola la regola della gravità.
    @Test
    void dischiScendonoDalBasso() {
        Forza4 p = new Forza4();
        assertEquals(0, p.gioca(3));
        assertEquals(1, p.gioca(3));
        assertEquals(Disco.ROSSO, p.get(0, 3));
        assertEquals(Disco.GIALLO, p.get(1, 3));
    }

    // Perché: un codice che accetta una colonna fuori dalla griglia viola il contratto di isValida.
    @Test
    void colonneFuoriIntervalloNonValide() {
        Forza4 p = new Forza4();
        assertFalse(p.isValida(-1));
        assertFalse(p.isValida(Forza4.COLONNE));
    }

    // Perché: un codice che cambia turno dopo una mossa non valida modifica lo stato senza giocare.
    @Test
    void mossaNonValidaNonCambiaTurno() {
        Forza4 p = new Forza4();
        assertThrows(IllegalArgumentException.class, () -> p.gioca(-1));
        assertEquals(Disco.ROSSO, p.getTurno());
        assertNull(p.get(0, 0));
    }

    // Perché: un codice che non riconosce una diagonale non dichiara il vincitore.
    @Test
    void riconosceVittoriaDiagonale() {
        Forza4 p = giocaTutte(new int[] {0, 1, 1, 2, 4, 2, 2, 3, 5, 3, 4, 3, 3});
        assertEquals(Disco.ROSSO, p.getVincitore());
        assertTrue(p.isFinita());
        assertNull(p.getTurno());
    }

}
