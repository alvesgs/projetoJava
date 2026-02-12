// Caracteristicas 

// -> Public: a classe é pública
// -> Class: palavra reservada
// -> Pessoa: nome da Classe

public class Pessoa {

    // Criação de atributos
    public String nome;
    public int idade;

    // método construtor: ajuda na criação de objetos e inicialização de atributos
    public Pessoa(String nome, int idade) {
        this.nome = nome;
        this.idade = idade;
    }

    public void apresentar() {
        System.out.println(" Olá, meu nome é " + nome + " tenho " + idade + " de Idade! ");
    }

    public static void main(String[] args) {

        // Criação de um objeto
        Pessoa p1 = new Pessoa("Vinícius", 15);
        Pessoa p2 = new Pessoa("Bartolomeu", 69);
        Pessoa p3 = new Pessoa("Albert Eistein", 100);
        
        // chamando o método apresentar()
        p1.apresentar();
        p2.apresentar();
        p3.apresentar();

    }

}
