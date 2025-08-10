package Loja1;

// Classe que representa um carrinho de compras
public class Carrinho {
    
    int tamanho = 5;    // Capacidade máxima do carrinho
    int contadorDeProdutos = 0;

    // Arrays paralelos para armazenar os dados dos produtos adicionados
    String[] nomes = new String[tamanho];
    double[] precos = new double[tamanho];
    int[] estoques = new int[tamanho];

    // Adiciona produto ao carrinho de compra
    public void adicionarProduto(Produto produto, int quantidade) {
        if (contadorDeProdutos >= tamanho) {
            System.out.println("Não é possível adicionar produtos no carrinho, carrinho cheio!");
            return;
        }

        nomes[contadorDeProdutos] = produto.getNome();
        precos[contadorDeProdutos] = produto.getPreco();
        estoques[contadorDeProdutos] = quantidade;
        contadorDeProdutos++;
    }

    // Verifica se o carrinho está vazio
    public boolean estaVazio() {
        if (contadorDeProdutos == 0) {
            System.out.println("Carrinho vazio");
            return true;
        } else {
            return false;
        }
    }

     // Getters dos Arrays paralelos
    public String getNome(int i) {
        if (i >= 0 && i < contadorDeProdutos) {
            return nomes[i];
        }
        return null;
    }

    public double getPreco(int i) {
        if (i >= 0 && i < contadorDeProdutos) {
            return precos[i];
        }
        return 0;
    }

    public int getEstoque(int i) {
        if (i >= 0 && i < contadorDeProdutos) {
            return estoques[i];
        }
        return 0;
    }
    // Calcula o valor total da compra no carrinho
    public double calcularTotal() {
        double total = 0;
        for (int i = 0; i < contadorDeProdutos; i++) {
            total += precos[i] * estoques[i];
        }
        return total;
    }
     // Exibe todos os itens do carrinho
    public void exibirCarrinho(){
        System.out.println("\nProdutos no carrinho:");
        for(int i = 0; i < contadorDeProdutos; i++){
            System.out.println("Nome: " + nomes[i] + "\nEstoque: "+estoques[i] + "\nValor: "+precos[i]);
            System.out.println("------------------------------");
        }
    }
}