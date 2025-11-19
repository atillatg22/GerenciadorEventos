package model;

public class IngressoCamarote extends Ingresso {
    private int valor;
    private String setor;
    private String beneficio;

    public IngressoCamarote(String codigo, int valor, String setor, String beneficio) {
        super(codigo);
        this.valor = valor;
        this.setor = setor;
        this.beneficio = beneficio;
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

    public String getBeneficio() {
        return beneficio;
    }

    public void setBeneficio(String beneficio) {
        this.beneficio = beneficio;
    }
}
