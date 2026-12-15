public abstract class OperaioSpecial extends Operaio
{
    //attributi
    private double indennita;

    //costruttore
    public OperaioSpecial(double indennita,double paga,String matricola, String cognome, String nome, String indirizzo)
    {
        super(paga,matricola, cognome, nome, indirizzo);
        this.indennita = indennita;
    }

    //getter e setter indennita
    public void setIndennita(double indennita)
    {
        this.indennita = indennita;
    }

    public double getIndennita()
    {
        return indennita;
    }

    public double guadagno()
    {
        return super.guadagno()+(indennita*4);
    }
    public String toString()
    {
        return "Matricola: "+matricola + "Cognome: "+cognome + "Nome: "+nome + "Indirizzo: "+indirizzo + "Paga: "+paga + "Ore di servizio: "+oreServizio + "Indennità: "+indennita;
    }
}