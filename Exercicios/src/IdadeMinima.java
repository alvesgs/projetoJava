import java.util.Scanner;

public class IdadeMinima {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Solicita a primeiro nota
        System.out.println("Digite a sua idade: ");
        int idade = scanner.nextInt();
        
        if (idade >= 16 ) {
            System.out.println("Você pode votar!");
        }else{
            System.out.println("Você não pode votar!");
        }
        
        scanner.close();
    }
}
