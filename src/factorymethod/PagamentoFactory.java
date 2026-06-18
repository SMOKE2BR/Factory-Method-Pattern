package factorymethod;

public class PagamentoFactory {
    public static IPagamento criarPagamento(String tipo) {
        switch (tipo.toLowerCase()) {
            case "cartao":
                return new PagamentoCartao();
            case "pix":
                return new PagamentoPix();
            case "boleto":
                return new PagamentoBoleto();
            case "dinheiro":
                return new PagamentoDinheiro();
            default:
                throw new IllegalArgumentException("Tipo de pagamento inválido: " + tipo);
        }
    }
}
