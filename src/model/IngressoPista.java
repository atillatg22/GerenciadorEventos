package model;

public class IngressoPista extends Ingresso {

    private int valor;
    private String setor;

    public IngressoPista(String codigo, int valor, String setor) {
        super(codigo);
        this.valor = valor;
        this.setor = setor;
    }

    public int getValor() {
        return valor;
    }

    public void setValor(int valor) {
        this.valor = valor;
    }

    public String getSetor() {
        return setor;
    }

    public void setSetor(String setor) {
        this.setor = setor;
    }

}
