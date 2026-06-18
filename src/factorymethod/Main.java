package factorymethod;

public class Main {
    public static void main(String[] args) {
        IPagamento pagamento1 = PagamentoFactory.criarPagamento("cartao");
        pagamento1.pagar(150.0);

        IPagamento pagamento2 = PagamentoFactory.criarPagamento("pix");
        pagamento2.pagar(75.5);

        IPagamento pagamento3 = PagamentoFactory.criarPagamento("boleto");
        pagamento3.pagar(200.0);

        IPagamento pagamento4 = PagamentoFactory.criarPagamento("dinheiro");
        pagamento4.pagar(50.0);
    }
}
