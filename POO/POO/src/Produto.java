public class Produto {
    // atributos 
    public String nome;
    public double preco;

    // método construtor com parâmetros
    public Produto (String nome, double preco){
        this.nome = nome;
        this.preco = preco;
    }

    // construtor padrão 
    public Produto (){
        this.nome = "Desconhecido";
        this.preco = 0.0;
    }
     
    public void apresentar() {
        System.out.println(nome);
        System.out.println(preco);
    }
    public static void main(String[] args) {

        // Criação de um objeto
        
        Produto prod1 = new Produto("Shampoo Clear Men Anti-Caspa", 15);
        Produto prod2 = new Produto("Doritos", 69);
        

        prod1.apresentar();
        prod2.apresentar();
       
    }
}

