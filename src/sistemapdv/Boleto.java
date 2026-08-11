/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistemapdv;

public class Boleto extends Pagamento {

    private String codigoBarras;

    //Construtor
    public Boleto(int nPagamento, double valorVenda,
            boolean statusTransacao, String codigoBarras) {
        super(nPagamento, valorVenda, statusTransacao);
        this.codigoBarras = codigoBarras;
    }

    public String getCodigoBarras() {
        return codigoBarras;
    }

    public void setCodigoBarras(String barraCodigo) {
        this.codigoBarras = barraCodigo;
    }
    
    //metodos
    
    @Override
    public void realizarPagamento() {
        if (getValorVenda() <= 0) {
            System.out.println("Pagamento invalido, tem que ser maior que zero");
            return;
        }
        if (codigoBarras == null || codigoBarras.trim().isEmpty()) {
            System.out.println("Pagamento não aprovado, informe o código de barras.");
            return;
        }

        setStatusTransacao(true);
        System.out.println("Pagamento via boleto realizado com sucesso");
    }

    @Override
    public void mostrarPagamento() {
        super.mostrarPagamento();
        System.out.println("Modalidade: Boleto");
        System.out.println("Codigo de barra: " + codigoBarras);
    }
}
