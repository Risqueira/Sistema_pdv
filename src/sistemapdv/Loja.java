package sistemapdv;

import java.util.ArrayList;

public class Loja {

    private ArrayList<Funcionario> funcionarios;
    private ArrayList<Pagamento> pagamentos;

    public Loja() {
        this.funcionarios = new ArrayList<>();
        this.pagamentos = new ArrayList<>();
    }

    // Cadastro de funcionário
    public void cadastroFuncionario(Funcionario novoFuncionario) {

        for (Funcionario funcionario : funcionarios) {

            if (funcionario.getId() == novoFuncionario.getId()) {
                System.out.println("Já existe um funcionario com esse ID.");
                return;
            }
        }

        funcionarios.add(novoFuncionario);
        System.out.println("Funcionario cadastrado com sucesso");
    }

    // Listar funcionários
    public void listarFuncioanario() {

        if (funcionarios.isEmpty()) {
            System.out.println("Não há funcionarios cadastrados!");
            return;
        }

        for (Funcionario funcionario : funcionarios) {
            funcionario.mostrarDados();
            System.out.println("----------------");
        }
    }

    // Cadastro de pagamentos
    public void cadastroPagamentos(Pagamento novoPagamento) {
        pagamentos.add(novoPagamento);
    }

    // Listar pagamentos
    public void listarPagamento() {

        if (pagamentos.isEmpty()) {
            System.out.println("Não há pagamentos cadastrados!");
            return;
        }

        for (Pagamento pagamento : pagamentos) {
            pagamento.mostrarPagamento();
            System.out.println("----------------");
        }
    }
}