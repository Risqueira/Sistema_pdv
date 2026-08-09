package sistemapdv;

public class OperadorCaixa extends Funcionario {

    private boolean status;
    private int numeroCaixa;

    //construtor
    public OperadorCaixa(int id, String nome, String cpf, double salario, String cargo,
    int numeroCaixa,boolean status) {
        super(id, nome, cpf, salario, cargo);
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
        status = true;
        System.out.println("Caixa aberto");
    }

    public void fecharCaixa() {
        status = false;
        System.out.println("Caixa fechado");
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
