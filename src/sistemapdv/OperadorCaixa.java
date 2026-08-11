package sistemapdv;

public class OperadorCaixa extends Funcionario {

    private boolean status;
    private int numeroCaixa;

    //construtor
    public OperadorCaixa(int id, String nome, String cpf, double salario, String cargo,
            int numeroCaixa, boolean status, String login, String senhaUsu) {
        super(id, nome, cpf, salario, cargo, login, senhaUsu);
        this.numeroCaixa = numeroCaixa;
        this.status = false;
    }

    //getters e setters
    public boolean isStatus() {
        return status;
    }

    public int getNumeroCaixa() {
        return numeroCaixa;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }

    public void setNumeroCaixa(int numeroCaixa) {
        this.numeroCaixa = numeroCaixa;
    }

    //metodos
    public void abrirCaixa() {
        if (status == true) {
            System.out.println("Caixa já está aberto");
        } else {
            System.out.println("Caixa foi aberto");
            status = true;
        }

    }

    public void fecharCaixa() {
        if (status == false) {
            System.out.println("Caixa já está fechado");
        } else {
            System.out.println("Caixa foi fechado");
            status = false;
        }
    }

    @Override
    public void mostrarDados() {
        super.mostrarDados();
        System.out.println("Número caixa: " + numeroCaixa);
        if (status == true) {
            System.out.println("Status: Aberto");
        } else {
            System.out.println("Status: Fechado");
        }

    }
}
