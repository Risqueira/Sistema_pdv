package sistemapdv;

public class Funcionario {

    private int id;
    private String nome;
    private String cpf;
    private double salario;
    private String cargo;
    private String login;
    private String senhaUsu;

    //construtor
    public Funcionario(int id, String nome, String cpf, double salario, String cargo, String login, String senhaUsu) {
        this.id = id;
        this.nome = nome;
        this.cpf = cpf;
        this.salario = salario;
        this.cargo = cargo;
        this.login = login;
        this.senhaUsu = senhaUsu;

    }

    //getters e setters
    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getCpf() {
        return cpf;
    }

    public double getSalario() {
        return salario;
    }

    public String getCargo() {
        return cargo;
    }

    public String getLogin() {
        return login;
    }

    public String getSenhaUsu() {
        return senhaUsu;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public void setSalario(double salario) {
        this.salario = salario;
    }

    public void setCargo(String cargo) {
        this.cargo = cargo;
    }

    public void setLogin(String login) {
        this.login = login;
    }

    public void setSenhaUsu(String senhaUsu) {
        this.senhaUsu = senhaUsu;
    }

    //metodos
    public void mostrarDados() {
        System.out.println("Nome do funcionario: " + nome);
        System.out.println("CPF do funcionario: " + cpf);
        System.out.println("Slario: " + salario);
        System.out.println("Cargo: " + cargo);
    }

}
