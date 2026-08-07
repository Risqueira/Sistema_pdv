package sistemapdv;

import java.util.ArrayList;


public class Loja {

    private ArrayList<Funcionario> funcionarios;
    private ArrayList<Pagamento> pagamentos;
    private ArrayList<Caixa> caixas;
    private int quantidade;

    public Loja() {
        this.funcionarios = new ArrayList<>();
        this.pagamentos = new ArrayList<>();
        this.caixas = new ArrayList<>();
    }

    //cadastro e listar funcionario
    public void cadastroFuncionario(Funcionario novoFuncionario) {
        this.funcionarios.add(novoFuncionario);
    }

    public void dadosFuncioanario() {
        if (this.funcionarios.isEmpty()) {
            System.out.println("Não há alunos cadastrados!");
            return;
        } else {
            for (Funcionario funcionario : funcionarios) {
                funcionario.mostrarDados();
                System.out.println(" ---------------- ");
            }
        }
    }
    
    //cadastro e listar caixa
    public void cadastroCaixa(Caixa novoCaixa) {
        this.caixas.add(novoCaixa);
    }

    public void dadosCaixa() {
        if (this.caixas.isEmpty()) {
            System.out.println("Não há alunos cadastrados!");
            return;
        } else {
            for (Caixa caixa : caixas) {
                caixa.mostrarDados();
                System.out.println(" ---------------- ");
            }
        }
    }
    
    //cadastro e listar pagamentos
    public void cadastroPagamentos(Pagamento novoPagamento) {
        this.pagamentos.add(novoPagamento);
    }

    public void dadosPagamento() {
        if (this.pagamentos.isEmpty()) {
            System.out.println("Não há alunos cadastrados!");
            return;
        } else {
            for (Pagamento pagamento : pagamentos) {
                pagamento.mostrarPagamento();
                System.out.println(" ---------------- ");
            }
        }
    }

}
