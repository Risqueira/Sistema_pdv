/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistemapdv;

public class CartaoDebito extends Cartao {

    private double saldoDisponivel;
    private String senha;
    
    
    //Construtores
    public CartaoDebito(int nPagamento, double valorVenda, boolean statusTransacao,
            String numeroCartao, String nomeTitular, String bandeira, String cvv,
            double saldoDisponivel, String senha) {
        super(nPagamento, valorVenda, statusTransacao, numeroCartao, nomeTitular, bandeira, cvv);
        this.saldoDisponivel = saldoDisponivel;
        this.senha = senha;
    }

    //getters e setters
    public double getSaldoDisponivel() {
        return saldoDisponivel;
    }

    public String getSenha() {
        return senha;
    }

    public void setSaldoDisponivel(double saldoDisponivel) {
        this.saldoDisponivel = saldoDisponivel;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }

    //metodos
    @Override
    public void realizarPagamento() {

        if (getValorVenda() <= 0) {
            System.out.println("Pagamento invalido, o valor deve ser maior que zero");
            return;
        }
        validarCartao();

        if (senha == null || senha.trim().isEmpty()) {
            System.out.println("Pagamento não aprovado, informe a senha do cartão");
            return;
        }

        if (saldoDisponivel < getValorVenda()) {
            System.out.println("Pagamento não aprovado, saldo insuficiente");
            return;
        }

        saldoDisponivel = saldoDisponivel - getValorVenda();
        System.out.println("Pagamento com cartão débito aprovado");
        setStatusTransacao(true);
    }

    @Override
    public void mostrarPagamento() {
        super.mostrarPagamento();
        System.out.println("Modalidade: Cartão de Débito");
        System.out.println("Saldo disponível: R$ " + saldoDisponivel);
        System.out.println("Senha: " + senha);
    }

}
