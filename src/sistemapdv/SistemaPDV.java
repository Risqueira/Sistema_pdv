package sistemapdv;

import java.util.Scanner;

public class SistemaPDV {

    public static void main(String[] args) {
        Loja loja = new Loja();
        Pagamento pagamento = null;
        Scanner ler = new Scanner(System.in);
        int opcao;

        do {
            System.out.println("\n===== SISTEMA PDV =====");
            System.out.println("1 - Cadastrar Gerente");
            System.out.println("2 - Cadastrar Operador de Caixa");
            System.out.println("3 - Realizar Pagamento");
            System.out.println("4 - Listar Funcionarios");
            System.out.println("5 - Listar Pagamentos");
            System.out.println("6 - Sair");
            System.out.print("Escolha uma opcao: \n");

            opcao = ler.nextInt();

            switch (opcao) {

                case 1:
                    System.out.println("----------Cadastro de gerente-------");

                    System.out.println("Digite o ID do gerente");
                    int idGerente = ler.nextInt();
                    ler.nextLine();

                    System.out.println("Digite o nome do gerente:");
                    String nomeGerente = ler.nextLine();

                    System.out.println("Digite CPF do gerente:");
                    String cpfGerente = ler.nextLine();

                    System.out.println("Digite o salário do gerente:");
                    double salarioGerente = ler.nextDouble();
                    ler.nextLine();

                    String cargoGerente = "Gerente";

                    System.out.println("Digite o setor do gerente;");
                    String setorGerente = ler.nextLine();

                    System.out.println("Digite o bonus do gerente:");
                    double bonusGerente = ler.nextDouble();
                    ler.nextLine();

                    Gerente gerente = new Gerente(
                            idGerente, nomeGerente, cpfGerente, salarioGerente,
                            cargoGerente, setorGerente, bonusGerente
                    );

                    loja.cadastroFuncionario(gerente);
                    break;

                case 2:
                    System.out.println("Cadastro de operador de caixa");

                    System.out.println("Digite o ID do operador de caixa");
                    int idOperador = ler.nextInt();
                    ler.nextLine();

                    System.out.println("Digite o nome do Operador do caixa:");
                    String nomeOperador = ler.nextLine();

                    System.out.println("Digite CPF do Operador do caixa:");
                    String cpfOperador = ler.nextLine();

                    System.out.println("Digite o salário do Operador do caixa:");
                    double salarioOperador = ler.nextDouble();

                    String cargoOperador = "Operador de caixa";

                    System.out.println("Digite o número do caixa:");
                    int numeroCaixa = ler.nextInt();

                    boolean status = false;

                    OperadorCaixa operadorCaixa = new OperadorCaixa(
                            idOperador, nomeOperador, cpfOperador, salarioOperador,
                            cargoOperador, numeroCaixa, status
                    );

                    loja.cadastroFuncionario(operadorCaixa);

                    break;

                case 3:

                    System.out.println("Digite a modalidade desejada para pagamento:");
                    System.out.println("1 - PIX");
                    System.out.println("2 - BOLETO");
                    System.out.println("3 - CARTÃO");

                    int modalidade = ler.nextInt();

                    System.out.println("Número do pagamento: ");
                    int numeroPagamento = ler.nextInt();

                    System.out.println("Valor da venda: ");
                    double valorVenda = ler.nextDouble();

                    switch (modalidade) {
                        case 1:
                            System.out.println("Digite a chave PIX:");
                            ler.nextLine();
                            String chavePix = ler.nextLine();

                            pagamento = new Pix(
                                    numeroPagamento, valorVenda, false, chavePix);
                            break;

                        case 2:
                            ler.nextLine();
                            System.out.println("Digite o codigo de barras: ");
                            String codigoBarras = ler.nextLine();

                            pagamento = new Boleto(
                                    numeroPagamento, valorVenda, false, codigoBarras);
                            break;

                        case 3:
                            System.out.println("Digite o tipo do cartão:");
                            System.out.println("1 - Debito");
                            System.out.println("2 - Credito");
                            int tipoCartao = ler.nextInt();

                            ler.nextLine();

                            System.out.println("Número do cartão:");
                            String numeroCartao = ler.nextLine();

                            System.out.println("Nome do titular:");
                            String nomeTitular = ler.nextLine();

                            System.out.println("Bandeira:");
                            String bandeira = ler.nextLine();

                            System.out.println("Código de segurança (CVV):");
                            String cvv = ler.nextLine();

                            // DÉBITO
                            if (tipoCartao == 1) {

                                System.out.println("Saldo disponível:");
                                double saldoDisponivel = ler.nextDouble();

                                ler.nextLine();

                                System.out.println("Senha do cartão:");
                                String senha = ler.nextLine();

                                pagamento = new CartaoDebito(
                                        numeroPagamento, valorVenda, false,
                                        numeroCartao, nomeTitular, bandeira,
                                        cvv, saldoDisponivel, senha
                                );
                            } else if (tipoCartao == 2) {
                                System.out.println("Digite a opçao:");
                                System.out.println("1 - A avista");
                                System.out.println("2 - Parcelado");
                                int opcaoCredito = ler.nextInt();

                                System.out.println("Limite disponivel:");
                                double limiteDisponivel = ler.nextDouble();

                                if (opcaoCredito == 1) {
                                    pagamento = new CartaoCredito(
                                            numeroPagamento, valorVenda, false, numeroCartao,
                                            nomeTitular, bandeira, cvv, limiteDisponivel);

                                } else if (opcaoCredito == 2) {
                                    System.out.println("Quantidade de parcelas:");
                                    int quantidadeParcelas = ler.nextInt();

                                    pagamento = new CartaoCredito(
                                            numeroPagamento, valorVenda, false, numeroCartao,
                                            nomeTitular, bandeira, cvv, limiteDisponivel, quantidadeParcelas);
                                } else {
                                    System.out.println("Opcao invalida");
                                }
                            } else {
                                System.out.println("Tipo do cartão invalido");
                            }
                            break;

                        default:
                            System.out.println("Modalidade invalida");
                            break;
                    }

                    if (pagamento != null) {
                        pagamento.realizarPagamento();
                        loja.cadastroPagamentos(pagamento);
                    }
                    break;

                case 4:
                    System.out.println("---------------------");
                    System.out.println("Lista de funcionarios");
                    System.out.println("----------------------");
                    loja.listarFuncioanario();
                    break;
                case 5:
                    System.out.println("----------------------");
                    System.out.println("Listar pagamentos");
                    System.out.println("----------------------");
                    loja.listarPagamento();
                    break;
                case 6:
                    System.out.println("ENCERRANDO O PROGRAMA");
                    break;

                default:
                    System.out.println("Opção inválida");
            }
        } while (opcao != 6);
        ler.close();

    }

}
