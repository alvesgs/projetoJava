import java.util.Scanner;
 
public class LoginSimples {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
 
        // Dados de acesso definidos
        String usuarioCorreto = "admin";
        String senhaCorreta = "1234";
 
        // Solicita o nome de usuário
        System.out.print("Digite o nome de usuário: ");
        String usuario = scanner.nextLine();
 
        // Solicita a senha
        System.out.print("Digite a senha: ");
        String senha = scanner.nextLine();
 
        // Verifica se usuário e senha estão corretos
        if (usuario.equals(usuarioCorreto) && senha.equals(senhaCorreta)) {
            System.out.println("Login realizado com sucesso!");
        } else {
            System.out.println("Usuário ou senha incorretos.");
        }
 
        scanner.close();
    }
}