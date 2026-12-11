public class Rappresentante extends Dipendente
{
    //attributi
    private double salario;
    private double commissioneSingola;
    private double numCommissioni;

    //costruttore
    public Rappresentante (double salario, double commissioneSingola, double numCommissioni, String matricola, String cognome, String nome, String indirizzo)
    {
        super(matricola, cognome, nome, indirizzo);
        this.salario = salario;
        this.commissioneSingola = commissioneSingola;
        this.commissioneSingola = numCommissioni;
    }

     //getter e setter stipendio
    public void setSalario(double salario)
    {
        this.salario = salario;
    }

    public double getSalario()
    {
        return salario;
    }

     //getter e setter commissioneSingola
    public void setCommissioneSingola(double commissioneSingola)
    {
        this.commissioneSingola = commissioneSingola;
    }

    public double getCommissioneSingola()
    {
        return commissioneSingola;
    }

     //getter e setter numCommissioni
    public void setNumCommissioni(double numCommissioni)
    {
        this.numCommissioni = numCommissioni;
    }

    public double getNumCommissioni()
    {
        return numCommissioni;
    }

    public double guadagno()
    {
        double totale = salario +(commissioneSingola * numCommissioni);
        return totale;
    }

    //metodo toString(mostraStato)
    public String toString()
    {
        return "Matricola: "+matricola + "Cognome: "+cognome + "Nome: "+nome + "Indirizzo: "+indirizzo + "Salario: "+salario + "Commissione: "+commissioneSingola + "Numero Commissioni: "+numCommissioni;
    }
}
