package factorymethod;

public class PagamentoBoleto implements IPagamento {
    @Override
    public void pagar(double valor) {
        System.out.println("Pagamento de R$" + valor + " realizado com Boleto.");
    }
}
