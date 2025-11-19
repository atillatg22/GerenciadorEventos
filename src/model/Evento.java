package model;
import java.util.ArrayList;

public class Evento {
    private String nome;
    private String local;
    private String artista;
    private String data;
    private int total_pista;
    private int valor_pista;
    private ArrayList<IngressoPista> ingressos_pista;
    private int total_camarote;
    private int valor_camarote;
    private ArrayList<IngressoCamarote> ingressos_camarote;

    public Evento(){}

    public Evento(String nome, String local, String artista, String data, int total_camarote, int total_pista, ArrayList<IngressoPista> ingressos_pista) {
        this.nome = nome;
        this.local = local;
        this.artista = artista;
        this.data = data;
        this.total_camarote = total_camarote;
        this.total_pista = total_pista;
        this.ingressos_pista = ingressos_pista;

    }

    public String getNome() {
        return this.nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getLocal() {
        return this.local;
    }

    public void setLocal(String local) {
        this.local = local;
    }

    public String getArtista() {
        return this.artista;
    }

    public void setArtista(String artista) {
        this.artista = artista;
    }

    public String getData() {
        return this.data;
    }

    public void setData(String data) {
        this.data = data;
    }

    public int getTotalCamarote() {
        return this.total_camarote;
    }

    public void setTotalCamarote(int total_camarote) {
        this.total_camarote = total_camarote;
    }

    public int getTotalPista() {
        return this.total_pista;
    }

    public void setTotalPista(int total_pista) {
        this.total_pista = total_pista;
    }

    public int getValorPista(){
        return this.valor_pista;
    }

    public void setValorPista(int valor_pista){
        this.valor_pista = valor_pista;
    }

    public int getValorCamarote(){
        return this.valor_camarote;
    }

    public void setValorCamarote(int valor_camarote){
        this.valor_camarote = valor_camarote;
    }

    public ArrayList<IngressoPista> getIngressosPista() {
        return this.ingressos_pista;
    }

    public void setIngressosPista(ArrayList<IngressoPista> ingressos_pista) {
        this.ingressos_pista = ingressos_pista;
    }

    public ArrayList<IngressoCamarote> getIngressosCamarote() {
        return this.ingressos_camarote;
    }

    public void setIngressosCamarote(ArrayList<IngressoCamarote> ingressos_camarote) {
        this.ingressos_camarote = ingressos_camarote;
    }

    public String toString() {
        return "Evento{" +
                "nome='" + nome + '\'' +
                ", local='" + local + '\'' +
                ", artista='" + artista + '\'' +
                ", data='" + data + '\'' +
                ", total_camarote=" + total_camarote +
                ", total_pista=" + total_pista +
                '}';
    }


}
