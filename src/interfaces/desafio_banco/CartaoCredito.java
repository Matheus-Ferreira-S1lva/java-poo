package interfaces.desafio_banco;

import java.time.YearMonth;

// Declara a classe CartaoCredito e "assina o contrato" da interface Pagamento
public class CartaoCredito implements Pagamento {

    // Atributos privados (encapsulados): só podem ser alterados pelos métodos 'set'
    private String numeroCartao;
    private String nomeTitular;
    private YearMonth validade;
    private String cvv;

    // Construtor: obriga quem criar o CartaoCredito a já passar todos os dados válidos
    public CartaoCredito(String numeroCartao, String nomeTitular, YearMonth validade, String cvv) {
        // Reutiliza os próprios métodos 'set' para não repetir as regras de validação
        setNumeroCartao(numeroCartao);
        setNomeTitular(nomeTitular);
        setValidade(validade);
        setCvv(cvv);
    }

    // Método para definir o número do cartão com validação
    public void setNumeroCartao(String numeroCartao) {
        // Verifica se é nulo OU (!) se NÃO tem entre 13 e 19 dígitos numéricos (\d)
        if (numeroCartao == null || !numeroCartao.matches("\\d{13,19}")) {
            throw new IllegalArgumentException("Número inválido");
        }
        this.numeroCartao = numeroCartao;
    }

    // Método para definir o nome do titular com validação
    public void setNomeTitular(String nomeTitular) {
        // Verifica se é nulo OU se está vazio / contém apenas espaços em branco
        if (nomeTitular == null || nomeTitular.isBlank()) {
            throw new IllegalArgumentException("Nome inválido");
        }
        this.nomeTitular = nomeTitular;
    }

    // Método para definir a data de validade do cartão
    public void setValidade(YearMonth validade) {
        // Verifica se é nulo OU se a data informada é anterior ao mês/ano atual
        if (validade == null || validade.isBefore(YearMonth.now())) {
            throw new IllegalArgumentException("Validade do cartão inválida");
        }
        this.validade = validade;
    }

    // Método para definir o código de segurança (CVV)
    public void setCvv(String cvv) {
        // Verifica se é nulo OU se NÃO contém exatamente 3 dígitos numéricos
        if (cvv == null || !cvv.matches("\\d{3}")) {
            throw new IllegalArgumentException("CVV inválido");
        }
        this.cvv = cvv;
    }

    // Implementa o método exigido pela interface Pagamento
    @Override
    public void processarPgto(double valor) {
        // Garante que o valor da compra não seja zero nem negativo
        if (valor <= 0) {
            throw new IllegalArgumentException("Valor inválido: o pagamento deve ser maior que zero.");
        }

        if (numeroCartao == null || nomeTitular == null ||
                validade == null || cvv == null) {

            throw new IllegalStateException("Dados do cartão incompletos.");
        }

        // Exibe a mensagem formatando o valor com 2 casas decimais e quebrando a linha
        System.out.printf("Pagamento de R$ %.2f processado com sucesso!%n", valor);
    }
}
