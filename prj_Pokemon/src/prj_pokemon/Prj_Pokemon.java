/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package pokemon;

/**
 *
 * @author Maksym
 */
public class main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
System.out.println("=== TEST PARTE 1 & 2: Creazione e Attacco ===");
        Pokemon p1 = new Pokemon("Pikachu", "Elettro", 12, 100);
        Pokemon p2 = new Pokemon("Charmander", "Fuoco", 10, 90);
        
        System.out.println("Risultato attacco p1 vs p2: " + p1.attacca(p2)); 
        
        System.out.println("Risultato attacco p2 vs p1: " + p2.attacca(p1)); 


        System.out.println("\n=== TEST ESTENSIONE: Mosse ===");
        p1.aggiungiMossa("Tuono", 10);
        p1.aggiungiMossa("Fulmine", 15);
        p1.aggiungiMossa("Attacco rapido", 5);
        p1.aggiungiMossa("Codacciaio", 20);
        
        System.out.print("Mosse di Pikachu: ");
        p1.stampaMosse(); 
        
        System.out.print("Provo ad aggiungere la 5° mossa: ");
        p1.aggiungiMossa("Locomotore", 10); 


        System.out.println("\n=== TEST PARTE 3 & 4: Storico Partite ===");
        p1.registraPartita(50);
        p1.registraPartita(25);
        p1.registraPartita(80);
        p1.registraPartita(40);
        
        System.out.println("Storico:");
        System.out.print(p1.stampaStorico()); 
        
        System.out.println("Record: " + p1.migliorPunteggio()); 
        System.out.println("Media: " + p1.mediaPunti()); 
        System.out.println("Vittorie: " + p1.partiteVinte()); 
        

        System.out.println("\n=== TEST AGGIUNTIVI: Metodi rimanenti ===");  
        System.out.println("Il punteggio 90 ha battuto il record? " + p1.haBattutoRecord(90));
        System.out.println("Il punteggio 60 ha battuto il record? " + p1.haBattutoRecord(60));
        
        System.out.println("\nAnalisi riassuntiva:");
        System.out.println(p1.analisiPokemon());
        
        System.out.println("\n=== TEST PARTE 5: Il Grande Combattimento ===");
        p2.aggiungiMossa("Braciere", 15);
        p2.aggiungiMossa("Graffio", 10);

        System.out.println("Situazione pre-combattimento:");
        System.out.println("Media punti Pikachu: " + p1.mediaPunti());
        System.out.println("Media punti Charmander: " + p2.mediaPunti());

        System.out.println("\n--- Inizia lo scontro! ---");
        p1.combatti(p2, 1, 0); 

        System.out.println("\nSituazione post-combattimento:");
        System.out.println("Nuovo storico Pikachu:\n" + p1.stampaStorico());
        System.out.println("Nuovo storico Charmander:\n" + p2.stampaStorico());

        System.out.println("\n=== TEST EXTRA: Potenza e Punti isolati ===");
        int potPikachu = p1.potenzaAttacco(3); 
        int puntiTeorici = p1.calcolaPuntiPartita(potPikachu); 
        
        System.out.println("Test manuale Pikachu - Mossa 'Codacciaio':");
        System.out.println("Potenza calcolata: " + potPikachu + " (Aspettato: 32)");
        System.out.println("Punti calcolati: " + puntiTeorici + " (Aspettato: 64)");
    }
    
}

package pokemon;

/**
 *
 * @author Maksym
 */
public class Pokemon {
    private String nome;
    private String tipo;
    private int livello;
    private int puntiVita;
    private String codicePokemon;
    
    private String[] mosse;
    private int[] danniMosse; 
    private int nMosse;
    
    private int[] puntiPartite; 
    private int nPartite;

    public Pokemon(String nome, String tipo, int livello, int puntiVita) {
        this.nome = nome;
        this.tipo = tipo;
        this.livello = livello;
        this.puntiVita = puntiVita;
        
        this.mosse = new String[4]; 
        this.danniMosse = new int[4]; 
        this.nMosse = 0;
        
        this.puntiPartite = new int[10]; 
        this.nPartite = 0;
        
        this.codicePokemon = generaCodice(); 
    }

    private String generaCodice() {
        String primeDueNome = nome.substring(0, 2);
        String ultimeDueTipo = tipo.substring(tipo.length() - 2);
        String codice = primeDueNome + ultimeDueTipo + livello;
        return codice.toUpperCase();
    }

    public String attacca(Pokemon other) {
        if (this.livello > other.livello) {
            return this.nome; 
        } else {
            return other.nome; 
        }
    }

    public void aggiungiMossa(String nomeMossa, int dannoMossa) {
        if (nMosse < 4) {
            mosse[nMosse] = nomeMossa;
            danniMosse[nMosse] = dannoMossa; 
            nMosse++;
        } else {
            System.out.println("Il Pokémon ha già 4 mosse!");
        }
    }

    public int potenzaAttacco(int indiceMossa) {
        if (indiceMossa >= 0 && indiceMossa < nMosse) {
            return livello + danniMosse[indiceMossa];
        } else {
            System.out.println("Indice mossa non valido!");
            return 0; 
        }
    }

    public int calcolaPuntiPartita(int potenza) {
        return potenza * 2;
    }

    public void stampaMosse() {
        for (int i = 0; i < nMosse; i++) {
            System.out.print(mosse[i] + " (Danno: " + danniMosse[i] + ")");
            if (i < nMosse - 1) {
                System.out.print(" | "); 
            }
        }
        System.out.println();
    }

    public void registraPartita(int punteggio) {
        if (nPartite < 10) {
            puntiPartite[nPartite] = punteggio;
            nPartite++;
        }
    }

    public String stampaStorico() {
        String storico = "";
        for (int i = 0; i < nPartite; i++) {
            storico += "Partita " + i + " -> " + puntiPartite[i] + "\n";
        }
        return storico;
    }

    public int migliorPunteggio() {
        int max = 0;
        for (int i = 0; i < nPartite; i++) {
            if (puntiPartite[i] > max) {
                max = puntiPartite[i];
            }
        }
        return max;
    }

    public double mediaPunti() {
        if (nPartite == 0) return 0;
        double somma = 0;
        for (int i = 0; i < nPartite; i++) {
            somma += puntiPartite[i];
        }
        return somma / nPartite;
    }

    public boolean haBattutoRecord(int punteggio) {
        return punteggio > migliorPunteggio();
    }

    public int partiteVinte() {
        int vinte = 0;
        for (int i = 0; i < nPartite; i++) {
            if (puntiPartite[i] > 50) { 
                vinte++;
            }
        }
        return vinte;
    }

    public String analisiPokemon() {
        return "Pokemon: " + nome + "\n" +
               "Miglior punteggio: " + migliorPunteggio() + "\n" +
               "Media punti: " + mediaPunti() + "\n" +
               "Partite vinte: " + partiteVinte();
    }
    
public void combatti(Pokemon avversario, int mossa1, int mossa2) {
    
    int miaPotenza = this.potenzaAttacco(mossa1);
    int suaPotenza = avversario.potenzaAttacco(mossa2);

    int mieiPunti = this.calcolaPuntiPartita(miaPotenza);
    int suoiPunti = avversario.calcolaPuntiPartita(suaPotenza);

    if (miaPotenza > suaPotenza) {
        mieiPunti += 20;
        System.out.println(this.nome + " vince il round!");
    } else if (suaPotenza > miaPotenza) {
        suoiPunti += 20;
        System.out.println(avversario.nome + " vince il round!");
    } else {
        System.out.println("Pareggio!");
    }

    this.registraPartita(mieiPunti);
    avversario.registraPartita(suoiPunti);
        
    }
}


