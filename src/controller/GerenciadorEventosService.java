package controller;
import model.Evento;
import model.Cliente;
import java.util.ArrayList;

public class GerenciadorEventosService {
    private static ArrayList<Evento> eventos = new ArrayList<Evento>();
    private static ArrayList<Cliente> clientes = new ArrayList<Cliente>();

    public static void adicionarEvento(Evento evento) {
        eventos.add(evento);
    }

    public static void adicionarCliente(Cliente cliente) {
        clientes.add(cliente);
    }

    public static void listarEventos() {
        for (Evento evento : eventos) {
            System.out.println(evento);
        }
    }

    public static void listarClientes() {
        for (Cliente cliente : clientes) {
            System.out.println(cliente);
        }
    }

    public static ArrayList<Evento> getEventos() {
        return eventos;
    }

    public static ArrayList<Cliente> getClientes() {
        return clientes;
    }
}
