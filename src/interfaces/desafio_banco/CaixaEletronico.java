
package interfaces.desafio_banco;

import java.time.YearMonth;
import java.time.LocalDate;
import java.util.Scanner;

public class CaixaEletronico {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite a forma de pagamento:");
        System.out.println("Opção 1 - Cartão de crédito");
        System.out.println("Opção 2 - Boleto");
        System.out.println("Opção 3 - Pix");

        int opcao = Integer.parseInt(sc.nextLine());

        TelaPgto pgto = new TelaPgto();

        switch (opcao) {
            case 1:
                System.out.println("Digite os dados do cartão:");

                System.out.println("Número do cartão:");
                String numero = sc.nextLine();

                System.out.println("Nome do titular:");
                String nome = sc.nextLine();

                System.out.println("Data de validade (AAAA-MM):");
                YearMonth validade = YearMonth.parse(sc.nextLine());

                System.out.println("CVV:");
                String cvv = sc.nextLine();

                CartaoCredito cartao =
                        new CartaoCredito(numero, nome, validade, cvv);

                pgto.selecionarFormaPgto(cartao);
                break;

            case 2:
                System.out.println("Digite os dados do boleto:");

                System.out.println("Código de barras:");
                String codigo = sc.nextLine();

                System.out.println("Data de vencimento (AAAA-MM-DD):");
                LocalDate vencimento = LocalDate.parse(sc.nextLine());

                Boleto boleto = new Boleto();
                boleto.setCodigoBarras(codigo);
                boleto.setDataVencimento(vencimento);

                pgto.selecionarFormaPgto(boleto);
                break;

            case 3:
                System.out.println("Digite os dados do Pix:");

                System.out.println("Chave Pix:");
                String chave = sc.nextLine();

                System.out.println("Instituição financeira:");
                String instituicao = sc.nextLine();

                Pix pix = new Pix();
                pix.setChavePix(chave);
                pix.setInstituicaoFinanceira(instituicao);

                pgto.selecionarFormaPgto(pix);
                break;

            default:
                System.out.println("Opção inválida!");
                sc.close();
                return;
        }

        System.out.println("Digite o valor do pagamento:");
        double valor = Double.parseDouble(sc.nextLine());

        pgto.confirmaPgto(valor);

        sc.close();
    }
}
