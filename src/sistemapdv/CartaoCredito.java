/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistemapdv;

/**
 *
 * @author Guilherme
 */
public class CartaoCredito extends Cartao {

    private double limiteDisponivel;
    private int quantidadeParcela;

    //construtor para pagamento a vista
    public CartaoCredito(int nPagamento, double valorVenda, boolean statusTransacao,
            String numeroCartao, String nomeTitular, String bandeira, String cvv,
            double limiteDisponivel) {
        super(nPagamento, valorVenda, statusTransacao, numeroCartao, nomeTitular, bandeira, cvv);
        this.limiteDisponivel = limiteDisponivel;
        this.quantidadeParcela = 1;
    }

    //construtor para pagamento parcelado
    public CartaoCredito(int nPagamento, double valorVenda, boolean statusTransacao,
            String numeroCartao, String nomeTitular, String bandeira, String cvv,
            double limiteDisponivel, int quantidadeParcela) {
        super(nPagamento, valorVenda, statusTransacao, numeroCartao, nomeTitular, bandeira, cvv);
        this.limiteDisponivel = limiteDisponivel;
        this.quantidadeParcela = quantidadeParcela;
    }

    //getters e setters
    public double getLimiteDisponivel() {
        return limiteDisponivel;
    }

    public int getQuantidadeParcela() {
        return quantidadeParcela;
    }

    public void setLimiteDisponivel(double limiteDisponivel) {
        this.limiteDisponivel = limiteDisponivel;
    }

    public void setQuantidadeParcela(int quantidadeParcela) {
        this.quantidadeParcela = quantidadeParcela;
    }
    
    //metodos
    
    @Override
    public void realizarPagamento() {
        if (getValorVenda() <= 0) {
            System.out.println("Pagamento inválido. O valor deve ser maior que zero.");
            return;
        }

        validarCartao();

        if (quantidadeParcela <= 0) {
            System.out.println("Quantidade de parcelas inválida.");
            return;
        }
        if (limiteDisponivel < getValorVenda()) {
            System.out.println("Pagamento não aprovado.");
            System.out.println("Motivo: limite insuficiente.");
            return;
        }
        limiteDisponivel = limiteDisponivel - getValorVenda();
        setStatusTransacao(true);
        System.out.println("Pagamento com cartão de crédito aprovado!");
    }

    @Override
    public void mostrarPagamento() {
        super.mostrarPagamento();
        System.out.println("Modalidade: Cartão de Crédito");
        System.out.println("Limite disponível: R$ " + limiteDisponivel);
        System.out.println("Quantidade de parcelas: " + quantidadeParcela);
        double valorParcela = getValorVenda() / quantidadeParcela;
        System.out.println("Valor total da compra: R$ " + getValorVenda());
        System.out.println("Valor de cada parcela: R$ " + valorParcela);
    }

}
