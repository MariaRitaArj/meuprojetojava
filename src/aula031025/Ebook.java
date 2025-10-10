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
    
    
}
