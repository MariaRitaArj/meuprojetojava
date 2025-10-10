package aula031025;

public class Ebook extends Obra{
    public Ebook(String urlMarcaDagua) {
        this.urlMarcaDagua = urlMarcaDagua;
    }

    public Ebook() {
        //TODO Auto-generated constructor stub
    }

    private String urlMarcaDagua;

    public String getUrlMarcaDagua() {
        return urlMarcaDagua;
    }

    public void setUrlMarcaDagua(String urlMarcaDagua) {
        this.urlMarcaDagua = urlMarcaDagua;
    }

    @Override
    public boolean aplicarDesconto(double porcentagem)
    {
        if(porcentagem > 0.7) {
            return false; // sai da função e não continua
        }

        double desconto = super.getValor() * porcentagem;
        super.setValor(super.getValor() - desconto); 
        return true;
    }
    
    
}
