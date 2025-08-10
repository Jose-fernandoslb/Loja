package Loja1;

// Essa Classe vai representar um produto na loja
public class Produto {
    String nome;
    double preco; 
    int estoque;

    public Produto(String nome, double preco, int estoque){
        this.nome = nome;
        this.preco = preco;
        this.estoque = estoque;

    }
    // Getters
    public String getNome() {
        return nome;
    }
    public double getPreco() {
        return preco;
    }
    public int getEstoque() {
        return estoque;
    }
     //Setters
    public void setNome(String novoNome) {
        this.nome = novoNome;
    }
    public void setPreco(double novoPreco) {
        if (novoPreco >= 0) { // validação
            this.preco = novoPreco;
        } else {
            System.out.println("Preço inválido!");
        }
    }
    public void setEstoque(int novoEstoque) {
        if (novoEstoque >= 0) { // validação
            this.estoque = novoEstoque;
        } else {
            System.out.println("Preço inválido!");
        }
    }
    // Adiciona quantidade ao estoque
    public void adicionarEstoque(int quantidade){
        if(quantidade >= 0){
                this.estoque += quantidade;
                System.out.println(quantidade+" Unidades de "+this.nome+" adicionados ao estoque.");
        }
        else if(quantidade < 0){
                int qtdpositiva = Math.abs(quantidade);
                this.estoque += qtdpositiva;
                System.out.println(qtdpositiva+" Unidades de "+this.nome+" adicionados ao estoque.");
        }
        else{
                System.out.println("A quantidade a ser adicionada deve ser positiva");
        }
    }
    // Remove quantidade do estoque (se houver o suficiente)
    public void removerEstoque(int quantidade){
        if(quantidade > 0 ){
            if(estoque >= quantidade){
                this.estoque -= quantidade;
                System.out.println(quantidade+" Unidades de "+this.nome+" removidos do estoque.");
            }
            else if(estoque < quantidade){
                    System.out.println("Erro: Estoque insuficiente. Operação cancelada.");
            }
            else{
                    System.out.println("Estoque insuficiente para remover "+quantidade+" Unidades de "+this.nome+", em estoque "+estoque);
            }
        }else{
            System.out.println("A quantidade a ser removida deve ser positiva");
        }
    }
    // Representação em String (usado para impressão)
    @Override
    public String toString() {
        return "Nome: " + nome + ", Preço: R$" + preco + ", Estoque: " + estoque;
    }
}