package oop.ExercicioBiblioteca;
//Crie um sistema simples de biblioteca utilizando conceitos básicos de classes em Java.
//O sistema deve ser composto por uma classe que represente um livro e uma classe para a biblioteca.

//A classe ExercicioBiblioteca.Livro deve ter os atributos título, autor, ano de publicação e disponibilidade (se o livro está disponível ou emprestado).
//Além disso, ela deve permitir a alteração da disponibilidade e a exibição das informações do livro.

//A classe ExercicioBiblioteca.Biblioteca deve conter um conjunto de livros e permitir adicionar novos livros, além de listar todos os livros cadastrados.
//O sistema deve possibilitar também a alteração da disponibilidade de um livro.

//Implemente uma classe principal para testar a funcionalidade do sistema, criando instâncias de livros e de uma biblioteca, e alterando as disponibilidades dos livros.

public class Livro {
    private String titulo;
    private String autor;
    private int anoPublicacao;
    private boolean disponibilidade;

    public Livro(String titulo, String autor, int anoPublicacao) {
        this.titulo = titulo;
        this.autor = autor;
        this.anoPublicacao = anoPublicacao;
        this.disponibilidade = true;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }


    public int getAnoPublicacao() {
        return anoPublicacao;
    }

    public void setAnoPublicacao(int anoPublicacao) {
        this.anoPublicacao = anoPublicacao;
    }

    public boolean getDisponibilidade() {
        return disponibilidade;
    }

    public void setDisponibilidade(boolean disponibilidade) {
        this.disponibilidade = disponibilidade;
    }

    public void exibirInfoLivro() {
        System.out.println("Título: " + getTitulo());
        System.out.println("Autor: " + getAutor());
        System.out.println("Ano de publicação: " + getAnoPublicacao());
        System.out.println("Disponibilidade: " + (disponibilidade ? "Disponível" : "Indisponível"));
        System.out.println("------------------------------");

    }
}
