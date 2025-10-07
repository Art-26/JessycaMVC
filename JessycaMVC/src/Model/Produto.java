package Model;

public class Produto {
    private int id;
    private String nome;
    private double preco;
    private int quantidade;

    // Construtor
    public Produto(int id, String nome, double preco, int quantidade) {
        this.id = id;
        this.nome = nome;
        this.preco = preco;
        this.quantidade = quantidade;
    }

    // Getters
    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public double getPreco() {
        return preco;
    }

    public int getQuantidade() {
        return quantidade;
    }

    // Setters (sem setter para ID, pois é gerado automaticamente)
    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setPreco(double preco) {
    	if (preco < 0) {
            throw new IllegalArgumentException("O preço não pode ser um valor negativo.");
        }
    	
    	this.preco = preco; 
    }

    public void setQuantidade(int quantidade) {
        if (quantidade < 0) {  // Validação básica para evitar valores negativos
            throw new IllegalArgumentException("A quantidade não pode ser um valor negativo.");
        }
    }

    // Método toString para facilitar a exibição (opcional, mas útil)
    @Override
    public String toString() {
        return "Produto [id=" + id + ", nome=" + nome + ", preco=" + preco + ", quantidade=" + quantidade + "]";
    }
}
