package interfaces.desafio_banco;

public class Pix implements Pagamento {
    private String chavePix;
    private String instituicaoFinanceira;

    public void setChavePix(String chavePix) {
        if  (chavePix == null || chavePix.isBlank()) {
                throw new IllegalArgumentException("Chave pix inválida");
        }
        this.chavePix = chavePix;
    }

    public void setInstituicaoFinanceira(String instituicaoFinanceira) {
        if (instituicaoFinanceira == null || instituicaoFinanceira.isBlank()) {
            throw new IllegalArgumentException("Instituição inválida");
        }
        this.instituicaoFinanceira = instituicaoFinanceira;
    }

    @Override
    public void processarPgto(double valor) {

    if (chavePix == null || instituicaoFinanceira == null || !Double.isFinite(valor) || valor <= 0) {
        throw new IllegalArgumentException("Processamento do pix falhou");
    }

    System.out.printf("Pagamento de R$ %.2f processado com sucesso!%n", valor);

    }
}
