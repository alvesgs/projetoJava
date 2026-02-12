public class Array02 {
    public static void main(String[] args) {
        // Arrays bidimencionais = matrizes 
        int [][] matrizNumerica = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9} // 2x2 
        };


        System.out.println("Elemento na posição [0,0]: " + matrizNumerica[0][0]);
        System.out.println("Elemento na posição [1,1]: " + matrizNumerica[1][1]);
        System.out.println("Elemento na posição [2,1]: " + matrizNumerica[2][1]);

        // Lendo array com for
         System.out.println("Todos os itens dentro do array:");
         for (int l = 0; 1 < matrizNumerica.length; l++){
            for(int c = 0; c < matrizNumerica [1].length; c++ ){
                System.out.println(matrizNumerica[1][c] + "");
            }
            System.out.println();
         } 
    }
}
