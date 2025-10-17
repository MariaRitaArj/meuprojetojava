package aula171025;

public class CartaoDeCredito extends MeioDePagamento{
    private String numeroCartão;
    private int parcelas;

    public CartaoDeCredito(double valor, String numeroCartao, int parcelas) {
        super(valor);
        this.numeroCartão = numeroCartao;
        this.parcelas = parcelas;
    }




    @Override
    public boolean processarPagamento() {
        System.out.println("\n Processando Pagagamento de Cartão de Crédito");
        super.exibirDetalhes();
        System.out.println("Final: " + this.numeroCartão.substring(this.numeroCartão.length()-4));
        System.out.println("Parcelas: " + this.parcelas + "x");
        
        if(this.valor > 0 && this.parcelas > 0){
            System.out.println("Transação autorizada!");
            return true;
        } else {
            System.out.println("Transação negada!");
            return false;
        }

    }


}
