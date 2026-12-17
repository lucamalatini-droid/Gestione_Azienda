public class Azienda 
{
    private String denominazione;
    private Dipendente[] dipendenti;
    private int numDipendenti;
    private int MAX_DIPENDENTI = 100;

    public Azienda(String denominazione) 
    {
        this.denominazione = denominazione;
        this.dipendenti = new Dipendente[MAX_DIPENDENTI];
        this.numDipendenti = 0;
    }

    //get e set denominazione
    public void setDenominazione(String denominazione)
    {
        this.denominazione = denominazione;
    }

    public String getDenominazione()
    {
        return denominazione;
    }

    //get e set dipendenti
    public Dipendente[] getDipendenti()
    {
        return dipendenti;
    }

    //get e set numDipendenti
    public int getNumDipendenti()
    {
        return numDipendenti;
    }

    public void setNumDipendenti()
    {
        this.numDipendenti = numDipendenti;
    }

    //metodo assumi
    public boolean assumiDipendente(Dipendente d)
    {
        if (numDipendenti< MAX_DIPENDENTI)
        {
            System.out.println("Dipendente assunto correttamente");
            numDipendenti+=1;
            return true;
        }
        else
        {
            System.out.println("Dipendente non assunto: Vettore pieno");
            return false;
        }
    }

    //metodo visualizza
    public void visualizzaDipendenti() 
    {
        if (numDipendenti == 0) 
        {
            System.out.println("Nessun dipendente attualmente in organico.");
            return;
        }
        System.out.println("\n--- AZIENDA: " + denominazione + " ---");
        for (int i = 0; i < numDipendenti; i++) 
        {
            System.out.println((i + 1) + ". " + dipendenti[i].toString());
        }
    }

    //metodo StipendiTotali
    public double stipendiTotali() 
    {
        double totale = 0;
        for (int i = 0; i < numDipendenti; i++) 
        {
            totale += dipendenti[i].guadagno();
            return totale;
        }
        return totale;
    }

    //metodo ricerca
    public int ricerca(String matricola) 
    { 
        for (int i = 0; i < numDipendenti; i++) 
        {
            if (dipendenti[i].getMatricola().equalsIgnoreCase(matricola)) 
            {
                return i;
            }
        }
        return -1; // se non lo trova
    }

    //metodo ricerca per nome
    public int ricercaNome(Dipendente d)
    {
        
    }

   
}

    
