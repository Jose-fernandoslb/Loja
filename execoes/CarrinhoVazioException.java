package Loja1.execoes;

// Exceção lançada quando o carrinho está vazio ao tentar finalizar a compra
public class CarrinhoVazioException extends Exception {
    public CarrinhoVazioException(String mensagem) {
        super(mensagem);
    }
}
