import java.util.Scanner;
 
public class AcessoSistema {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
 
        // Solicita a idade
        System.out.print("Digite sua idade: ");
        int idade = scanner.nextInt();
 
        // Limpa o buffer antes de ler a senha como texto
        scanner.nextLine();
 
        // Solicita a senha
        System.out.print("Digite sua senha: ");
        String senha = scanner.nextLine();
 
        // Define a senha correta
        String senhaCorreta = "1234";
 
        // Verifica as condições de acesso
        if (idade >= 18 && senha.equals(senhaCorreta)) {
            System.out.println("Acesso permitido.");
        } else {
            System.out.println("Acesso negado.");
        }
 
        scanner.close();
    }
}