package Loja1.execoes;

// Exceção lançada quando o produto não for encontrado no catálogo
public class ProdutoNaoEncontradoException extends Exception {
    public ProdutoNaoEncontradoException(String mensagem) {
        super(mensagem);
    }
}

