package oop.ExercicioBiblioteca;

public class SistemaBiblioteca {
    public static void main(String[] args) {
        Biblioteca biblioteca = new Biblioteca();

        Livro HarryPooter = new Livro("O Pequeno Príncipe", "Antoine de Saint-Exupéry", 1943);
        Livro SenhorDosAneis = new Livro("Dom Casmurro", "Machado de Assis", 1899);
        Livro Narnia = new Livro("A Revolução dos Bichos", "George Orwell", 1945);
        Livro Conde = new Livro("Crime e Castigo", "Fiódor Dostoiévski", 1866);
        Livro Despossuidos = new Livro("A República", "Platão", 380);
        Livro Memorias = new Livro("Os Miseráveis", "Victor Hugo", 1862);
        Livro Bichos = new Livro("Dom Quixote", "Miguel de Cervantes", 1605);
        Livro Draculda = new Livro("Vidas Secas", "Graciliano Ramos", 1938);
        Livro CodigoDavinci = new Livro("O Hobbit", "J. R. R. Tolkien", 1937);
        Livro Suor = new Livro("Em Busca de Sentido", "Viktor Frankl", 1946);

        biblioteca.adicionarLivro(HarryPooter);
        biblioteca.adicionarLivro(SenhorDosAneis);
        biblioteca.adicionarLivro(Narnia);
        biblioteca.adicionarLivro(Conde);
        biblioteca.adicionarLivro(Despossuidos);
        biblioteca.adicionarLivro(Memorias);
        biblioteca.adicionarLivro(Bichos);
        biblioteca.adicionarLivro(Draculda);
        biblioteca.adicionarLivro(CodigoDavinci);
        biblioteca.adicionarLivro(Suor);

        biblioteca.alterarDisponibilidade("O Pequeno Príncipe", false);
        biblioteca.listarLivros();
    }
}
