package com.petshop;

import java.util.Scanner;

public class Menu {

    private AnimalDAO dao = new AnimalDAO();
    private Scanner sc = new Scanner(System.in);

    public void exibir() {
        int opc = -1;

        while (opc != 0) {
            System.out.println("\n=== MENU PETSHOP ===");
            System.out.println("1 - Cadastrar Animal");
            System.out.println("2 - Consultar Animal");
            System.out.println("3 - Listar Todos");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");
            opc = sc.nextInt();

            switch (opc) {
                case 1: cadastrar(); break;
                case 2: consultar(); break;
                case 3: listar(); break;
                case 0: System.out.println("Saindo..."); break;
                default: System.out.println("Opção inválida.");
            }
        }
    }

    private void cadastrar() {
        System.out.println("\n--- Cadastro de Animal ---");
        System.out.print("Nome: ");
        String nome = sc.next();

        System.out.print("Idade: ");
        int idade = sc.nextInt();

        System.out.print("Tipo (1 = Cachorro, 2 = Gato): ");
        int tipo = sc.nextInt();

        Animal a = (tipo == 1)
                ? new Cachorro(0, nome, idade)
                : new Gato(0, nome, idade);

        dao.inserir(a);

        System.out.println("Animal salvo no banco com sucesso!");
    }

    private void consultar() {
        System.out.print("\nID do animal: ");
        int id = sc.nextInt();

        Animal a = dao.consultar(id);

        if (a == null) {
            System.out.println("Animal não encontrado.");
        } else {
            System.out.println(a);
            System.out.print("Som: ");
            a.emitirSom();
        }
    }

    private void listar() {
        System.out.println("\n--- Lista de Animais ---");
        for (Animal a : dao.listarTodos()) {
            System.out.println(a);
        }
    }
}
