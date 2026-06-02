package questao_prova;

interface Pagamento {
    void processarPagamento(double valor);
}
abstract class Transacao implements Pagamento {
    protected double taxa;
    public Transacao(double taxa) {
        this.taxa = taxa;
    }
    public abstract void gerarRecibo();
}
class CartaoCredito extends Transacao {
    public CartaoCredito(double taxa) {
        super(taxa);
    }
    @Override
    public void processarPagamento(double valor) {
        System.out.println("Processando pagamento de Cartão de Crédito: " + (valor + taxa));
    }
    @Override
    public void gerarRecibo() {
        System.out.println("Recibo de pagamento com Cartão de Crédito");
    }
}
class TesteTransacao {
    public static void main(String[] args) {
        Transacao transacao = new CartaoCredito(5.0);
        transacao.processarPagamento(100.0);
        transacao.gerarRecibo();
    }
}
