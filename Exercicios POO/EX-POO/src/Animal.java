// Polimorfismo de sobrescrita

public class Animal {
    public void fazerSom(){
        System.out.println("O animal faz um som.");
    }
     
}

class Cachorro extends Animal {
    @Override
    public void fazerSom(){
        System.out.println("O cachorro late. au au!");
    }
    
}
class Gato extends Animal{
    @Override
    public void fazerSom(){
        System.out.println("O gato mia. miau miau!");
    }
}