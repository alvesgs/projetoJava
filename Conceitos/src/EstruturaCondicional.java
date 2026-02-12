public class EstruturaCondicional {
    public static void main(String[] args) {
        int numero = 25; 

        // Estrutura simples
        if(numero > 0) {
            System.out.println("É positivo!");
        }

        // Estrutura composta 
        if (numero > 0) {
            System.out.println("É positivo!");
        } else{ 
            System.out.println("É negativo!");
        }

        // Estrutura aninhada
        if (numero > 0) {
            System.out.println("É positivo!");
        }else if (numero < 0) {
            System.out.println("É negativo!");
        }else{
            System.out.println("É nulo!");
        }
    }
}
