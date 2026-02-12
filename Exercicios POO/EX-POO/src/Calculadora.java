// Polimorfismo - sobrecarga de métodos 

public class Calculadora {
    public int somar(int a, int b){
        return a + b;
    }

    public double somar (double a, double b){
        return a + b;
    }

    public int somar (int a, int b, int c){
        return a + b + c;
    }

public static void main(String[] args) {

        // Criação de um objeto
        Calculadora calc = new Calculadora();
        System.out.println("Soma 01: " +calc.somar(5, 10));
        System.out.println("Soma 02: " +calc.somar(5.5, 10.2));
        System.out.println("Soma 03: " +calc.somar(1, 2, 3));
       
    }








}


