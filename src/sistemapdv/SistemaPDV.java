package sistemapdv;

import java.util.Scanner;

public class SistemaPDV {

    public static void main(String[] args) {
        Loja loja = new Loja();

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
                    System.out.println("Realizar pagamento");

                    System.out.println("Número do pagamento: ");
                    int numeroPagamento = ler.nextInt();

                    System.out.println("Valor da venda: ");
                    double valorVenda = ler.nextDouble();

                    System.out.println("Digite a modalidade:");
                    System.out.println("1 - Dinheiro");
                    System.out.println("2 - Pix");
                    int modalidade = ler.nextInt();

                    boolean statusTransacao = false;

                    Pagamento pagamento = new Pagamento(
                            numeroPagamento, valorVenda,
                            modalidade, statusTransacao
                    );

                    pagamento.realizarPagamento();
                    loja.cadastroPagamentos(pagamento);
                    break;

                case 4:
                    System.out.println("Lista de funcionarios");
                    loja.listarFuncioanario();
                    break;
                case 5:
                    System.out.println("Listar pagamentos");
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
