package interfaces.desafio_banco;

public class TelaPgto {
    private Pagamento formaSelecionada;

    public void selecionarFormaPgto(Pagamento p) {
        this.formaSelecionada = p;
    }

     /* Polimorfismo: formaSelecionada.processarPgto(valor);
     Se formaSelecionada guardar um Pix, executará o processamento do Pix
     Se guardar um Boleto, executará o processamento do boleto
     Se guardar um CartaoCredito, executará o processamento do cartão
      */
    public void confirmaPgto(double valor) {
        if (formaSelecionada == null) {
            throw new IllegalStateException("Nenhuma forma de pagamento foi selecionada.");
        }
        formaSelecionada.processarPgto(valor);
    }
}
