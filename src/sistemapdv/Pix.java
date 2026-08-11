/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistemapdv;

public class Pix extends Pagamento{
    
    private String chavePix;
    
    //Construtor
    public Pix(int nPagamento, double valorVenda, boolean statusTransacao, String chavePix) {
        super(nPagamento, valorVenda, statusTransacao);
        this.chavePix = chavePix;
    }
    
    //getters e setters
    public String getChavePix() {
        return chavePix;
    }

    public void setChavePix(String chavePix) {
        this.chavePix = chavePix;
    }
    
    //Metodos
    @Override
    public void realizarPagamento(){
        if (getValorVenda() <= 0) {
            System.out.println("Pagamento invalido, tem que ser maior que zero");
            return;
        }
        if(chavePix == null || chavePix.trim().isEmpty()){
            System.out.println("Pgamento invalido, informe a chave pix.");
            return;
        }
        setStatusTransacao(true);
        System.out.println("Pamento via PIX realizado com sucesso");
    }
    
    @Override
    public void mostrarPagamento(){
        super.mostrarPagamento();
        System.out.println("Modalidade: PIX");
        System.out.println("Chave PIX: " + chavePix);
    }
    
}
