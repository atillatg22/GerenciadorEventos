package view;
import java.util.Scanner;

import controller.ClienteService;
import controller.EventoService;
import controller.GerenciadorEventosService;

public class Menu {

    public static void exibirMenu() {
        System.out.println("===== Gerenciador de Eventos =====");
        System.out.println("1. Evento");
        System.out.println("2. Cliente");
        System.out.println("3. Eventos");
        System.out.println("4. Sair");
       
    }

    public static int escolherAcao(){
        Scanner scan = new Scanner(System.in);

        System.out.print("\nEscolha uma opcao: ");
        int opcao = scan.nextInt();

        switch (opcao) {
            case 1:
                MenuEvento.executar();
                break;
            
            case 2:
                ClienteService.cadastrarCliente();
                break;
            case 3:
                GerenciadorEventosService.listarEventos();
                break;

            case 4:
                System.out.println("Saindo...");
                break;
            default:
                break;
        }


        return opcao;
    }

    public static void executar() {
        int opcao = 0;
        while (opcao != 5){
            exibirMenu();
            opcao = escolherAcao();
        }
    }
}
