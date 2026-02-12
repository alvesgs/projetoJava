public class TipoDados {
    public static void main(String[] args) {
        // tipo primitivo 
        byte numero = 8;  // Tipo byte: armazena até 8 bits 
        int idade = 25; // Tipo int: armazena dados inteiros 
        double altura = 1.69; // Tipo double: armazena numero do tipo ponto flutuante
        float peso = 75.5f; // Tipo float: armazena numero do tipo ponto flutuante com precisão simples
        boolean ativo = true; //Tipo boleeano: True ou False
        char inicial = 'D'; // Tipo de dado caractere: armazena apenas 1 caracter

        // Classes wrapper 
        Byte numeroWrapper = numero; // Tipo Byte 
        Integer idadeWrapper = idade; // Tipo Inteiro 
        Double alturaWrapper = altura; // Tipo flutuante
        Float pesoWrapper = peso; // Tipo ponto flutuante 
        Boolean ativoWrapper = ativo; // Tipo booleano  

        String nome = "Deyson"; // Tipo String 

        // Saída 
        System.out.println(numero);
        System.out.println(idade);
        System.out.println(altura);
        System.out.println(peso);
        System.out.println(ativo);
        System.out.println(inicial);
        System.out.println(nome);
    }
}
