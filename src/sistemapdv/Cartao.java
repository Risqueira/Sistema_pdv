/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistemapdv;

public class Cartao extends Pagamento {

    private String numeroCartao;
    private String nomeTitular;
    private String bandeira;
    private String cvv;
    
    //Construtor
    public Cartao(int nPagamento, double valorVenda, boolean statusTransacao,
            String numeroCartao, String nomeTitular, String bandeira, String cvv) {
        super(nPagamento, valorVenda, statusTransacao);
        this.numeroCartao = numeroCartao;
        this.nomeTitular = nomeTitular;
        this.bandeira = bandeira;
        this.cvv = cvv;
    }
    
    //Getters e setters
    public String getNumeroCartao() {
        return numeroCartao;
    }

    public String getNomeTitular() {
        return nomeTitular;
    }

    public String getBandeira() {
        return bandeira;
    }

    public String getCvv() {
        return cvv;
    }

    public void setNumeroCartao(String numeroCartao) {
        this.numeroCartao = numeroCartao;
    }

    public void setNomeTitular(String nomeTitular) {
        this.nomeTitular = nomeTitular;
    }

    public void setBandeira(String bandeira) {
        this.bandeira = bandeira;
    }

    public void setCvv(String cvv) {
        this.cvv = cvv;
    }
    
    //metodos
    
    public void validarCartao() {
        if (numeroCartao == null || numeroCartao.trim().isEmpty()) {
            System.out.println("Informe o número do cartão.");
            return;
        }
        if (nomeTitular == null || nomeTitular.trim().isEmpty()) {
            System.out.println("Informe o nome do titular.");
            return ;
        }
        if (bandeira == null || bandeira.trim().isEmpty()) {
            System.out.println("Informe a bandeira do cartão.");
            return;
        }
        if (cvv == null || cvv.trim().isEmpty()) {
            System.out.println("Informe o código de segurança (CVV).");
            return ;
        }
    }

    @Override
    public void mostrarPagamento() {
        super.mostrarPagamento();
        System.out.println("Número do cartão: " + numeroCartao);
        System.out.println("Nome do titular: " + nomeTitular);
        System.out.println("Bandeira: " + bandeira);
        System.out.println("CVV: " + cvv);
    }

}
