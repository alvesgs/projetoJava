public class OperadorTernario {
    public static void main(String[] args) {
        int numero  = 10;
        
        // condição ? valor verdadeiro : valor falso 
        String soma = (numero > 0) ? "Ele é positivo": "Ele é nulo ou negativo";
        System.out.println("Resultado: " + soma);

    }
}
