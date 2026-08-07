
package sistemapdv;


public class Caixa extends Funcionario{
    private boolean status;

    //construtor
    public Caixa(boolean status, int id, String nome, String cpf, double salario, String cargo) {
        super(id, nome, cpf, salario, cargo);
        this.status = status;
    }

    //getters e setters
    public boolean isStatus() {
        return status;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }
    
    //metodos
    public void abrirCaixa(){
        status = true;
        System.out.println("Caixa aberto");
    }
    public void fecharCaixa(){
        status = false;
        System.out.println("Caixa fechado");
    }
    @Override
    public void mostrarDados(){
        super.mostrarDados();
        if(status == true){
            System.out.println("Status: Aberto");
        }else{
             System.out.println("Status: Fechado");
        }

    }
}
