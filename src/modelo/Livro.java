package modelo;
import java.time.format.DateTimeFormatter;
import java.time.LocalDateTime;

public class Livro {
    private int id;
    private int quantidade;
    private String genero;
    private String autor;
    private LocalDateTime dataCadastro;

    public Livro(int id, int quantidade, String genero, String autor) {
        this.id = id;
        this.quantidade = quantidade;
        this.genero = genero;
        this.autor = autor;
        this.dataCadastro = LocalDateTime.now();
    }

    public int getId() {
        return id;
    }

    public String getGenero() {
        return genero;
    }
    
    DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
    public String toString() {
        return "ID: " + id +
               " | Autor: " + autor +
               " | Gênero: " + genero +
               " | Quantidade: " + quantidade +
               " | Cadastrado em: " + dataCadastro.format(formato);
    }
}