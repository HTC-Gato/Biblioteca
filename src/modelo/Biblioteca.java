package modelo;

import java.time.LocalDate;

public class Biblioteca {



    private Livro[] livros;
    private int contadorLivros;

    public Biblioteca(String nome, String cep, String area, String nomeProprietario, LocalDate dataCadastro) {

        livros = new Livro[10]; 
        contadorLivros = 0;
    }

    public void adicionarLivro(Livro livro) {
        if (contadorLivros < livros.length) {
            livros[contadorLivros] = livro;
            contadorLivros++;
        } else {
            System.out.println("Limite de livros atingido!");
        }
    }

    public void listarLivros() {
        for (int i = 0; i < contadorLivros; i++) {
            System.out.println(livros[i]);
        }
    }

    public void filtrarPorGenero(String genero) {
        for (int i = 0; i < contadorLivros; i++) {
            if (livros[i].getGenero().equalsIgnoreCase(genero)) {
                System.out.println(livros[i]);
            }
        }
    }

 
    }
