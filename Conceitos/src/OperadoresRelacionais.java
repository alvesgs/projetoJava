public class OperadoresRelacionais {
    public static void main(String[] args) {
        int a = 10;
        int b = 5; 

        // igualdade 
        boolean igual = (a == b);
        System.out.println("Igualdade: " + igual);

        // diferença 
        boolean diferente = (a != b);
        System.out.println("Diferença:" + diferente);

        // maior que 
         boolean maior = (a > b);
        System.out.println("Maior que: " + maior);

        // maior ou igual 
         boolean maiorIgual = (a >= b);
        System.out.println("Maior ou igual: " + maiorIgual);

        // menor que 
         boolean menor = (a < b);
        System.out.println("Menor que: " + menor);

        // menor ou igual 
         boolean menorIgual = (a <= b);
        System.out.println("Maior ou igual: " + menorIgual);
    }
}
