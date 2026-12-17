import java.io.IOException;

/**
 * Classe principale dell'applicazione.
 * Punto di partenza standard.
 *
 * @author Nome Cognome
 * @version 1.0
 */
public class App 
{

    /**
     * Metodo principale (entry point) avviato dalla Java Virtual Machine.
     *
     * @param args Eventuali argomenti passati da riga di comando.
     * @throws IOException In caso di errore durante la lettura dallo stream di input.
     */
    public static void main(String[] args) throws IOException 
    {
        String titoloProgetto = "Esercitazione Java 25 - 4ª ITT";
        stampaIntestazione(titoloProgetto);

        String denominazione = Utility.leggiString("Inserisci la denominazione dell'azienda: ");
        Azienda miaAzienda = new Azienda(denominazione);

        String[] opzioniMenu = 
        {
            "Assumi dipendente",
            "Vedi dipendenti",
            "Gestione stipendi (suddivisi per categoria)",
            "Cerca dipendente"
        };

        String[] opzioniCategorie = 
        {
            "Dirigente",
            "Rappresentante",
            "Operaio",
            "Operaio Specializzato"
        };

        int scelta = 0;
        int sceltaCategoria = 0;

        do {
            scelta = Utility.mostraMenu("GESTIONE PERSONALE - " + denominazione, "Fine", opzioniMenu);

            switch (scelta) 
            {
                case 1:
                    sceltaCategoria = Utility.mostraMenu("SCEGLI CATEGORIA", "Annulla", opzioniCategorie);

                    if (sceltaCategoria == 0) 
                    {
                        System.out.println("Operazione annullata.");
                        break;
                    }

                    if (sceltaCategoria < 1 || sceltaCategoria > 4) 
                    {
                        System.out.println("Categoria non valida!");
                        break;
                    }

                    String matricola = Utility.leggiString("Inserisci matricola: ");
                    String nome = Utility.leggiString("Inserisci nome: ");
                    String cognome = Utility.leggiString("Inserisci cognome: ");
                    String indirizzo = Utility.leggiString("Inserisci indirizzo: ");

                    Dipendente nuovoDipendente;

                    switch (sceltaCategoria) 
                    {
                        case 1:
                            double stipendio = Utility.leggiDouble("Inserisci stipendio settimanale: ");
                            nuovoDipendente = new Dirigente(stipendio,matricola,cognome,nome,indirizzo);
                            break;

                        case 2:
                            double salario = Utility.leggiDouble("Inserisci salario base mensile: ");
                            double commissioni = Utility.leggiDouble("Inserisci importo singola commissione: ");
                            int numCommissioni = Utility.leggiIntero("Inserisci numero commissioni nel mese: ");
                            nuovoDipendente = new Rappresentante(salario, commissioni, numCommissioni, matricola, cognome, nome, indirizzo);
                            break;

                        case 3:
                            double paga = Utility.leggiDouble("Inserisci paga oraria: ");
                            int totOre = Utility.leggiIntero("Inserisci ore settimanali lavorate: ");
                            nuovoDipendente = new Operaio(paga,matricola,cognome,  nome,  indirizzo);
                            break;

                        case 4:
                            double pagaSpecial = Utility.leggiDouble("Inserisci paga oraria: ");
                            int totOreSpec = Utility.leggiIntero("Inserisci ore settimanali lavorate: ");
                            double indennita = Utility.leggiDouble("Inserisci indennità settimanale aggiuntiva: ");
                            nuovoDipendente = new OperaioSpecial( indennita, pagaSpecial, matricola,  cognome,  nome, indirizzo);
                            break;
                    }

                case 2:
                    miaAzienda.visualizzaDipendenti();
                    break;

                case 3:
                    
                    break;

                case 4:
                    String matCercata = Utility.leggiString("Inserisci la matricola del dipendente da cercare: ");
                    int pos = miaAzienda.ricerca(matCercata);

                    if (pos != -1) 
                    {
                        System.out.println("Dipendente trovato alla posizione " + (pos + 1) + " (indice " + pos + "):");
                        System.out.println(miaAzienda.getDipendenti()[pos].toString());
                    } else 
                    {
                        System.out.println("Dipendente non trovato.");
                    }
                    break;

                case 0:
                    System.out.println("Chiusura del programma in corso...");
                    break;

                default:
                    System.out.println("Scelta non valida!");
                    break;
            }

        } while (scelta != 0);
    }

    /**
     * Metodo di utilità che stampa a video un titolo incorniciato.
     *
     * @param titolo Il testo da visualizzare come intestazione.
     */
    public static void stampaIntestazione(String titolo) {
        System.out.println("=========================================");
        System.out.println("===   " + titolo);
        System.out.println("=========================================");
    }
}