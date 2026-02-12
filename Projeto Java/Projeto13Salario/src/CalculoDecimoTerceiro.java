import java.util.Scanner;

public class CalculoDecimoTerceiro {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);

        // Entrada de dados
        System.out.println("----------Calculadora de Décimo Terceiro---------");
        System.out.print("Digite o valor bruto do seu salário mensal: R$ ");
        double salarioBruto = scanner.nextDouble();

        System.out.print("Digite a quantidade de meses trabalhados no ano (1 á 12):");
        int mesesTrabalhados = scanner.nextInt();

        // Validação dos meses
        if (mesesTrabalhados < 1 || mesesTrabalhados > 12) {
            System.out.print("Numero de meses inválidos. O valor deve ser entre 1 e 12!");
            scanner.close();
            return;
        }

        System.out.println("Digite o Número de dependentes. ");
        int numeroDependentes = scanner.nextInt();

        // Parte 02 calculos - 01

        // - Decimo Terceiro Bruto
        double decimoTerceiroBruto = (salarioBruto / 12) * mesesTrabalhados;

        // - primeira parcela
        double primeiraParcela = decimoTerceiroBruto / 2;

        // Parte 03 calculo do desconto do INSS
        double descontoInss = 0;

        if (decimoTerceiroBruto <= 1518.00) {
            descontoInss = decimoTerceiroBruto * 0.075;
        } else if (decimoTerceiroBruto <= 2793.88) {
            descontoInss = (decimoTerceiroBruto * 0.09) - 22.77;
        } else if (decimoTerceiroBruto <= 4190.83) {
            descontoInss = (decimoTerceiroBruto * 0.12) - 106.59;
        } else if (decimoTerceiroBruto <= 8157.41) {
            descontoInss = (decimoTerceiroBruto * 0.14) - 190.40;
        } else {
            descontoInss = decimoTerceiroBruto - 1142.03;
        }

        // Parte 04: calculo de IRRF
        double valorDeducaoDependente = 273.23;
        double baseDeCalculoIrrf = decimoTerceiroBruto - descontoInss - (numeroDependentes * valorDeducaoDependente);

        double descontoIrrf = 0;
        if (baseDeCalculoIrrf <= 2259.20) {
            descontoIrrf = 0;
        } else if (baseDeCalculoIrrf >= 2259.21 && baseDeCalculoIrrf <= 2826.65) {
            descontoIrrf = (baseDeCalculoIrrf * 0.075) - 169.44;
        } else if (baseDeCalculoIrrf >= 2826.66 && baseDeCalculoIrrf <= 3751.05) {
            descontoIrrf = (baseDeCalculoIrrf * 0.15) - 381.44;
        } else if (baseDeCalculoIrrf >= 3751.06 && baseDeCalculoIrrf <= 4664.68) {
            descontoIrrf = (baseDeCalculoIrrf * 0.225) - 662.77;
        } else {
            descontoIrrf = (baseDeCalculoIrrf * 0.275) - 896.00;
        }

        // Calculo segunda parcela
        double segundaParcela = decimoTerceiroBruto - primeiraParcela - descontoInss - descontoIrrf;

        // Exibição dos dados
        System.out.println("\n---- relatório de Calculo de 13 Salário ----");
        System.out.printf("Salário Bruto Base R$ %.2f\n", salarioBruto);
        System.out.printf("Meses Trabalhados: %d\n", mesesTrabalhados);
        System.out.println("------------------------------------------------------");
        System.out.printf("Valor Bruto do 13 Salário: R$ %.2f\n", decimoTerceiroBruto);
        System.out.println("------------------------------------------------------");
        System.out.printf("Adiantamento da Primeira Parcela: R$ %.2F\n", primeiraParcela);
        System.out.println("--------------Desconto da Segunda Parcela--------------------");
        System.out.printf("(.) INSS: R$ %.2f\n", descontoInss);
        System.out.printf("(.) IRRF: R$ %2.f\n", descontoIrrf);
        System.out.print("------------------------------------------------------");
        System.out.printf("Valor Liquido da Segunda Parcela: R$ %.2f\n", segundaParcela);
        System.out.print("======================================================");

        double totalLiquido = primeiraParcela + segundaParcela;
        System.out.printf("Total Liquido a Receber (1 e 2): R$ %.2f\n", totalLiquido);

        scanner.close();

    }
}
