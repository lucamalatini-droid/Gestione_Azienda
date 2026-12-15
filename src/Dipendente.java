public abstract class Dipendente
{
    //attributi
    protected String matricola;
    protected String cognome;
    protected String nome;
    protected String indirizzo;

    public Dipendente(String matricola, String cognome, String nome, String indirizzo)
    {
        this.matricola  = matricola;
        this.cognome  = cognome;
        this.nome  = nome;
        this.indirizzo  = indirizzo;
    }

    //getter e setter
    //get e set matricola 
    public void setMatricola(String matricola)
    {
        this.matricola = matricola;
    }

    public String getMatricola()
    {
        return matricola;
    }

    //get e set cognome 
    public void setCognome(String cognome)
    {
        this.cognome = cognome;
    }

    public String getCognome()
    {
        return cognome;
    }

    //get e set nome 
    public void setNome(String nome)
    {
        this.nome = nome;
    }

    public String getNome()
    {
        return nome;
    }

    //get e set indirizzo
    public void setIndirizzo(String indirizzo)
    {
        this.indirizzo = indirizzo;
    }

    public String getIndirizzo()
    {
        return indirizzo;
    }
    
    public abstract double guadagno();
    
    public String toString()
    {
        return "matricola: "+matricola + "cognome: "+cognome + "nome: "+nome + "indirizzo: "+indirizzo;
    }
}