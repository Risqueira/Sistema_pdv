package sistemapdv;

public class Gerente extends Funcionario {

    private String setor;
    private double bonus;

    public Gerente(int id, String nome, String cpf, double salario, String cargo, String setor, double bonus) {
        super(id, nome, cpf, salario, cargo);
        this.setor = setor;
        this.bonus = bonus;
    }

    public String getSetor() {
        return setor;
    }

    public double getBonus() {
        return bonus;
    }

    public void setSetor(String setor) {
        this.setor = setor;
    }

    public void setBonus(double bonus) {
        this.bonus = bonus;
    }

    @Override
    public void mostrarDados() {
        super.mostrarDados();
        System.out.println("Setor: " + setor);
        System.out.println("Bonus: R$ " + bonus);
    }

}
