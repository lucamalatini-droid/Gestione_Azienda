public abstract class Operaio extends Dipendente
{
    //attributi
    protected double paga;
    protected double oreServizio;

    //costruttore
    public Operaio(double paga,String matricola, String cognome, String nome, String indirizzo)
    {
        super(matricola, cognome, nome, indirizzo);
        this.paga = paga; 
    }

    //getter e setter paga
    public void setPaga(double paga)
    {
        this.paga = paga;
    }

    public double getPaga()
    {
        return paga;
    }

    //getter e setter oreServizio
    public void setOreServizio(double oreServizio)
    {
        this.oreServizio = oreServizio;
    }

    public double getOreServizio()
    {
        return oreServizio;
    }

    public double guadagno()
    {
        double totale = paga * oreServizio;
        return totale;
    }

    public String toString()
    {
        return "Matricola: "+matricola + "Cognome: "+cognome + "Nome: "+nome + "Indirizzo: "+indirizzo + "Paga: "+paga + "Ore di servizio: "+oreServizio;
    }
}
