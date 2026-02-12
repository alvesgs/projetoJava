import java.util.Scanner;

public class ClassificacaoDeNota {
    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in); 
        
        
        System.out.println("Digite a sua nota: ");
        int nota = input.nextInt();
        

        switch (nota) {
            case 0,1,2,3,4: System.out.println("Insuficiente"); break;
            case 5,6: System.out.println("Regular"); break;
            case 7,8: System.out.println("Bom"); break;
            case 9,10: System.out.println("Excelente"); break;
            default: System.out.println("Nota inválida");
                
        }
    input.close();
    }
}
