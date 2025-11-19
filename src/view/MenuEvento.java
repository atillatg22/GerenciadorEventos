package view;
import java.util.Scanner;

import controller.ClienteService;
import controller.EventoService;
import controller.GerenciadorEventosService;

public class MenuEvento {

    public static void exibirMenu() {
        System.out.println("===== Eventos =====");
        System.out.println("1. Cadastrar");
        System.out.println("2. Listar");
        System.out.println("3. Atualizar");
        System.out.println("4. Sair");
       
    }

    public static int escolherAcao(){
        Scanner scan = new Scanner(System.in);

        System.out.print("\nEscolha uma opcao: ");
        int opcao = scan.nextInt();

        switch (opcao) {
            case 1:
                EventoService.cadastrarEvento();
                break;
            
            case 2:
                GerenciadorEventosService.listarEventos();
                break;
            case 3:
                // Placeholder for update event functionality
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
        while (opcao != 4){
            exibirMenu();
            opcao = escolherAcao();
        }
    }
}
