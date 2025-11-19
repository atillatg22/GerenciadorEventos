package controller;
import model.Evento;
import model.IngressoCamarote;
import model.IngressoPista;

public class GerenciadorIngressosService {
    public static void emitirIngressos(Evento evento) {
        int valor_pista = evento.getValorPista();
        for (int i = 0; i < evento.getTotalPista(); i++) {
            String codigo = evento.getNome() + String.format("%04d", i + 1);
            IngressoPista ingresso_pista = new IngressoPista(codigo, valor_pista, "Geral");
            EventoService.adicionarIngressoAoEvento(evento, ingresso_pista);
        }

        int valor_camarote = evento.getValorCamarote();
        for (int i = 0; i < evento.getTotalPista(); i++) {
            String codigo = evento.getNome() + String.format("%04d", i + 1);
            IngressoCamarote ingresso_camarote = new IngressoCamarote(codigo, valor_camarote, "Vip", "Open Bar");
            EventoService.adicionarIngressoAoEvento(evento, ingresso_camarote);
        }

        EventoService.listarIngressosDoEvento(evento);
       
        
    }
}
