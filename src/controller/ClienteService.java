package controller;

import java.util.Scanner;

import model.Cliente;

public class ClienteService {
    public static void cadastrarCliente() {
        Scanner scan = new Scanner(System.in); 

        System.out.println("Cadastro de Cliente:");

        System.out.println("Nome: ");
        String nome = scan.nextLine();

        System.out.println("CPF: ");
        String cpf = scan.nextLine();

        System.out.println("Email: ");
        String email = scan.nextLine();

        System.out.println("Telefone: ");
        String telefone = scan.nextLine();

        System.out.println("Idade: ");
        int idade = scan.nextInt();

        Cliente cliente = new Cliente(nome, cpf, email, telefone, idade);

        GerenciadorEventosService.adicionarCliente(cliente);
    }
}
