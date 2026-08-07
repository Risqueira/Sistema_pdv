package sistemapdv;

import java.util.Scanner;

public class SistemaPDV {

    public static void main(String[] args) {
        Loja loja = new Loja();

        //adiçao dos funcionarios
        Funcionario func1 = new Funcionario(
                1, "xiru", "1234567",
                1200, "programador");
        loja.cadastroFuncionario(func1);

        Funcionario func2 = new Funcionario(
                2, "xiruzao", "1234",
                2000, "O programador");
        loja.cadastroFuncionario(func2);

        //adição do caixas
        Caixa caixa1 = new Caixa(
                false, 1, "xiru", "1234567",
                1200, "programador");
        loja.cadastroCaixa(caixa1);

        Caixa caixa2 = new Caixa(
                false, 2, "xiruzao", "1234",
                2000, "O programador");
        loja.cadastroCaixa(caixa2);

        //adição dos pagamentos
        Pagamento pag1 = new Pagamento(
                1, 25.50, "pix", true);
        loja.cadastroPagamentos(pag1);

        Pagamento pag2 = new Pagamento(
                2, 50, "crédito", false);
        loja.cadastroPagamentos(pag2);

        Scanner ler = new Scanner(System.in);
        int opcao;

        do {
            System.out.println("\n===== SISTEMA PDV =====");
            System.out.println("1 - Cadastrar Funcionario");
            System.out.println("2 - Cadastrar Caixa");
            System.out.println("3 - Realizar Pagamento");
            System.out.println("4 - Listar Funcionarios");
            System.out.println("5 - Listar Caixas");
            System.out.println("6 - Listar Pagamentos");
            System.out.println("7 - Sair");
            System.out.print("Escolha uma opcao: \n");
            
            opcao = ler.nextInt();
            
            switch (opcao){
                
                case 1:
                    System.out.println("Cadastro de funcionario");
                    break;
                case 2: 
                    System.out.println("Cadastro de caixa");
                    break;
                case 3:
                    System.out.println("Realizar pagamento");
                    
                    break;
                case 4:
                    System.out.println("Lista de funcionarios");
                    loja.dadosFuncioanario();
                    break;
                case 5:
                    System.out.println("Lista de caixas");
                    loja.dadosCaixa();
                    break;
                case 6:
                    System.out.println("Listar pagamentos");
                    loja.dadosPagamento();
                    break;
                case 7:
                    System.out.println("ENCERRANDO O PROGRAMA");
                    break;
                    
                default:
                    System.out.println("Opção inválida");
            }
        }while(opcao != 7);
        ler.close();

    }

}
