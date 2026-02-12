// Super Classe = Pai
public class Humano {
    // atribultos
    public String nome;
    public boolean pensar;

   // método construtor 
    public Humano (String nome, boolean pensar){
    this.nome = nome;
    this.pensar = pensar;
}

// método apresentar 
    public void apresentar(){
        System.out.println("Meu nome é " + nome);
    }



// SubClasse = Filho
public static class Brasileiro extends Humano {
    
    public String idioma;
    public String nacionalidade;

    public Brasileiro (String nome, boolean pensar, String idioma, String nacionalidade){
        super(nome, pensar);
        this.idioma = idioma; 
        this.nacionalidade = nacionalidade;
    }

    public void Falar (){
        System.out.println("Eu sou "+nacionalidade+" e falo " +idioma+"!");
    }


    public static void main (String[] args){
       Brasileiro b1 = new Brasileiro("Vinicius", true , "Português", "Brasileiro");
        b1.apresentar();
        b1.Falar();
}

}

}
