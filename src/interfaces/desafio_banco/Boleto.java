package interfaces.desafio_banco;

import java.time.LocalDate;

public class Boleto implements Pagamento {
    private String codigoBarras;
    private LocalDate dataVencimento;

    public void setCodigoBarras(String codigoBarras) {
        if (codigoBarras == null || codigoBarras.isBlank() || !codigoBarras.matches("\\d+")) {
            throw new IllegalArgumentException("Código de barras inválido.");
        }
        this.codigoBarras = codigoBarras;
    }

    public void setDataVencimento(LocalDate dataVencimento) {
        if  (dataVencimento == null || dataVencimento.isBefore(LocalDate.now())) {
            throw new IllegalArgumentException("Boleto vencido");
        }
        this.dataVencimento = dataVencimento;
    }

    @Override
    public void processarPgto(double valor) {
        if (codigoBarras == null || dataVencimento == null || !Double.isFinite(valor)
                || valor <= 0 || dataVencimento.isBefore(LocalDate.now())) {
            throw new IllegalArgumentException("Processamento falhou");
        }
        System.out.printf("Pagamento de R$ %.2f processado com sucesso!%n", valor);    }
}
