class Produto {
    // atributos privados
    private String nome;
    private double preco;
    private int quantidade;
 
    // construtor
    public Produto(String nome, double preco, int quantidade) {
        this.nome = nome;
        this.preco = preco;
        this.quantidade = quantidade;
    }
 
    // métodos de acesso
    public String getNome() {
        return nome;
    }
 
    public void setNome(String nome) {
        this.nome = nome;
    }
 
    public double getPreco() {
        return preco;
    }
 
    public void setPreco(double preco) {
        this.preco = preco;
    }
 
    public int getQuantidade() {
        return quantidade;
    }
 
    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }
 
    public void reporEstoque(int quantidade) {
        if (quantidade > 0) {
            this.quantidade += quantidade;
            System.out.println("Estoque reposto. Nova quantidade: " + this.quantidade);
        } else {
            System.out.println("Quantidade inválida para reposição.");
        }
    }
 
    public void vender(int quantidade) {
        if (quantidade > 0 && quantidade <= this.quantidade) {
            this.quantidade -= quantidade;
            System.out.println("Venda realizada. Nova quantidade: " + this.quantidade);
        } else {
            System.out.println("Quantidade inválida para venda ou estoque insuficiente.");
        }
    }
 
    public static void main(String[] args) {
        Produto produto = new Produto("Caneta", 1.50, 100);
 
        // System.out.println("Produto: " + produto.nome + " | Preço: R$" +
        // produto.getPreco() + " |Quantidade: " + produto.getQuantidade());
 
        System.out.println("Produto: " + produto.nome + " | Preço: R$" + produto.getPreco() + " |Quantidade: "
                + produto.getQuantidade());
 
        produto.setNome("Bic");
 
        System.out.println(produto.getNome());
       
        produto.reporEstoque(50);
 
        produto.vender(30);
 
        produto.vender(150);
    }
 
}