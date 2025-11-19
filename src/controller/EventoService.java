package controller;

import model.Evento;
import model.Ingresso;
import model.IngressoPista;
import model.IngressoCamarote;

import java.util.ArrayList;
import java.util.Scanner;

public class EventoService {
    public static void cadastrarEvento() {
        Scanner scan = new Scanner(System.in); 

        System.out.println("Cadastro de Evento:");

        System.out.println("Nome do evento: ");
        String nome = scan.nextLine();

        System.out.println("Local do evento: ");
        String local = scan.nextLine();

        System.out.println("Artista principal: ");
        String artista = scan.nextLine();

        System.out.println("Data do evento (DD/MM/AAAA): ");
        String data = scan.nextLine();

        System.out.println("Total de ingressos para camarote: ");
        int total_camarote = Integer.parseInt(scan.nextLine());

        System.out.println("Total de ingressos para pista: ");
        int total_pista = Integer.parseInt(scan.nextLine());


        Evento evento = new Evento(nome, local, artista, data, total_camarote, total_pista, new ArrayList<IngressoPista>());

        GerenciadorEventosService.adicionarEvento(evento);
        GerenciadorIngressosService.emitirIngressos(evento);

    }

    public static void adicionarIngressoAoEvento(Evento evento, IngressoPista ingresso_pista) {
        
        ArrayList<IngressoPista> ingressos_pista = evento.getIngressosPista();
        ingressos_pista.add(ingresso_pista);
        evento.setIngressosPista(ingressos_pista);

    }

    public static void adicionarIngressoAoEvento(Evento evento, IngressoCamarote ingresso_camarote) {
    
        ArrayList<IngressoCamarote> ingressos_camarote = evento.getIngressosCamarote();
        ingressos_camarote.add(ingresso_camarote);
        evento.setIngressosCamarote(ingressos_camarote);
    }

    public static void listarIngressosDoEvento(Evento evento) {
        for (Ingresso ingresso : evento.getIngressosPista()) {
            System.out.println(ingresso.getCodigo());
        }
    }
}
