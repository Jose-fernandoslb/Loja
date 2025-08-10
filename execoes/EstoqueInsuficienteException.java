package Loja1.execoes;

// Exceção lançada quando o estoque do produto estiver insuficiente
public class EstoqueInsuficienteException extends Exception {
    public EstoqueInsuficienteException(String mensagem) {
        super(mensagem);
    }
}
