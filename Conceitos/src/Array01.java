public class Array01 {
    public static void main(String[] args) {
        // Inicialização de um Array 
        int [] numeros = {1, 2, 3, 4, 5};

        System.out.println("Primeiro elemento:" + numeros[0]);
        System.out.println("Primeiro elemento:" + numeros[1]);
        System.out.println("Primeiro elemento:" + numeros[2]);


        // Lendo array com For
        System.out.println("Todos os itens dentro do array:");
        for(int c = 0; c < numeros.length; c++){
            System.out.println(numeros[c]);
        }

    }
}
