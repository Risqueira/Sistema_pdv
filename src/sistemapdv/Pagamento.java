package sistemapdv;

public class Pagamento {

    private int nPagamento;
    private double valorVenda;
    private int modalidade;
    private boolean statusTransacao;

    //construtor
    public Pagamento(int nPagamento, double valorVenda, int modalidade, boolean statusTransacao) {
        this.nPagamento = nPagamento;
        this.valorVenda = valorVenda;
        this.modalidade = modalidade;
        this.statusTransacao = false;
    }

    //getters e setters
    public int getnPagamento() {
        return nPagamento;
    }

    public double getValorVenda() {
        return valorVenda;
    }

    public int getModalidade() {
        return modalidade;
    }

    public boolean isStatusTransacao() {
        return statusTransacao;
    }

    public void setnPagamento(int nPagamento) {
        this.nPagamento = nPagamento;
    }

    public void setValorVenda(double valorVenda) {
        this.valorVenda = valorVenda;
    }

    public void setModalidade(int modalidade) {
        this.modalidade = modalidade;
    }

    public void setStatusTransacao(boolean statusTransacao) {
        this.statusTransacao = statusTransacao;
    }

    //metodos
    public void realizarPagamento() {
        if (modalidade <= 0) {
            System.out.println("Informe a modalidade do pagamento correta");
            return;
        }

        if (valorVenda <= 0) {
            System.out.println("Pagamento invalido");
            return;
        }

        statusTransacao = true;
        System.out.println("Pagamento realizado com sucesso");
    }

    public void mostrarPagamento() {
        System.out.println("Número da venda: " + nPagamento);
        System.out.println("Valor da venda: " + valorVenda);

        switch (modalidade) {
            case 1:
                System.out.println("Modalidade: Dinheiro");
                break;
            default:
                System.out.println("Modalidade: PIX");
                break;
        }

        if (statusTransacao == true) {
            System.out.println("Status da transação: APROVADO");
        } else {
            System.out.println("Status da transação: NEGADO");
        }

    }
}
