
package sistemapdv;

import java.util.ArrayList;
import sistemapdv.Funcionario;

public class Loja {
    private ArrayList<Funcionario> funcionarios;
    private ArrayList<Pagamento> pagamentos;
    private ArrayList<Caixa> caixas;
    private int quantidade;
    
    public class Cadastro{
        public ArrayList<Funcionario> funcionario;
    }
    
    public void Cadastro(){
        funcionarios = new Funcionario ArrayList<>();
    }
    
    public void consultarFuncionarios(){
        for(int i = 0; i< quantidade; i++){
            funcionarios[i].mostrarDados();
            System.out.println("----------------------------------------");
        }
    }
}
