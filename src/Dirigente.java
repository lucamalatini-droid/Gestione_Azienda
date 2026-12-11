public abstract class Dirigente extends Dipendente 
{
    //attributi
    private double stipendio;

    //costruttore
    public Dirigente(double stipendio,String matricola, String cognome, String nome, String indirizzo)
    {
        super(matricola, cognome, nome, indirizzo);
        this.stipendio = stipendio;
    }

    //getter e setter stipendio
    public void setStipendio(double stipendio)
    {
        this.stipendio = stipendio;
    }

    public double getStipendio()
    {
        return stipendio;
    }

    public double guadagno()
    {
        double totale = stipendio * 4;
        return totale;
    }
    //metodo toString(mostraStato)
    public String toString()
    {
        return "Matricola: "+matricola + "Cognome: "+cognome + "Nome: "+nome + "Indirizzo: "+indirizzo + "Stipendio: "+stipendio;
    }

}
