package app;

import java.time.LocalDate;
import java.util.Scanner;

import modelo.Biblioteca;
import modelo.Livro;


public class Principal {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Biblioteca biblioteca = new Biblioteca(
                "Biblioteca: Armazém do Conhecimento",
                "77000-000",
                "Centro",
                "Heitor Teixeira de Carvalho",
                LocalDate.now()
        );

        int opcao;

        do {
        	System.out.println("Biblioteca: Armazém do Conhecimento");
        	System.out.println("77000-000");
        	System.out.println("Centro");
        	System.out.println("Propietário: Heitor Teixeira de Carvalho");
            System.out.println("\n=== MENU ===");
            System.out.println("1 - Cadastrar livro");
            System.out.println("2 - Listar livros");
            System.out.println("3 - Filtrar por gênero");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");

            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {

                case 1:
                    System.out.print("ID: ");
                    int id = sc.nextInt();

                    System.out.print("Quantidade: ");
                    int quantidade = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Autor: ");
                    String autor = sc.nextLine();

                    System.out.print("Gênero: ");
                    String genero = sc.nextLine();

                    Livro livro = new Livro(id, quantidade, genero, autor);
                    biblioteca.adicionarLivro(livro);
                    break;

                case 2:
                    biblioteca.listarLivros();
                    break;

                case 3:
                    System.out.print("Digite o gênero: ");
                    String g = sc.nextLine();
                    biblioteca.filtrarPorGenero(g);
                    break;

            }

        } while (opcao != 0);

        sc.close();
    }
}
