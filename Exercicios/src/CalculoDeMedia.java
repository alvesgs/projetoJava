import java.util.Scanner;

public class CalculoDeMedia {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Solicita a primeiro nota
        System.out.println("Digite a primeira nota: ");
        Double nota1 = scanner.nextDouble();
        
        // Solicita a segunda nota
        System.out.println("Digite a segunda nota: ");
        Double nota2 = scanner.nextDouble();
        
        // Solicita a segunda nota
        System.out.println("Digite a terceira nota: ");
        Double nota3 = scanner.nextDouble();
        
        // Calcula a soma
        Double media = (nota1 + nota2 + nota3) / 3;
        
        // Exibe o resultado
        System.out.println("A Media desse aluno é: " + media);
        scanner.close();
    }

  }

