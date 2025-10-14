package oop.Relacionamento;

import javax.swing.text.Document;
import java.util.ArrayList;
import java.util.List;

public class RelacionamentoEntreObjetos {
    static class Motorista {
        private String nome;

        public Motorista(String nome) {
            this.nome = nome;
        }

        public void dirigir(Carro carro) {
            System.out.println(this.nome + " está dirigindo o carro " + carro.getModelo());
        }
    }

    static class Carro {
        private String modelo;

        public Carro(String modelo) {
            this.modelo = modelo;
        }

        public String getModelo() {
            return this.modelo;
        }
    }

    static class Curso {
        private String nome;
        private List<Aluno> alunos;

        // CONSTRUTOR
        public Curso(String nome) {
            this.nome = nome;
            this.alunos = new ArrayList<>();
        }

        public void adicionarAluno(Aluno aluno) {
            this.alunos.add(aluno);
            System.out.println(aluno.getNome() + " foi adicionado ao curso " + this.nome);
        }
    }

    // CLASSE ALUNO
    public static class Aluno {
        // ATRIBUTOS
        private String nome;

        // CONSTRUTOR
        public Aluno(String nome) {
            this.nome = nome;
        }

        public String getNome() {
            return this.nome;
        }
    }

    static class Impressora{
        public void imprimir(Documento documento) {
            System.out.println("Imprimindo documento: " + documento.getConteudo());
        }
    }

    static class Documento {
        private String conteudo;
        public Documento(String conteudo) {
            this.conteudo = conteudo;
        }

        public String getConteudo() {
            return this.conteudo;
        }
    }

    static class Computador {
        private CPU cpu;

        public Computador( String modeloCPU) {
            this.cpu = new CPU(modeloCPU);
        }

        public void ligar() {
            System.out.println("Ligando o computador com CPU " + cpu.getModelo());
        }
    }

    private static class CPU {
        private String modelo;
        public CPU(String modelo) {
            this.modelo = modelo;
        }

        public String getModelo() {
            return this.modelo;
        }
    }

    public static void main(String[] args) {
        System.out.println("==== ASSOCIAÇÃO ====");
        Motorista m1 = new Motorista("Braia");
        Carro c1 = new Carro("Skyline");
        m1.dirigir(c1);

        System.out.println("==== AGREGAÇÃO ====");
        Curso curso = new Curso("Engenharia de Software");
        Aluno aluno1 = new Aluno("Fábio");
        Aluno aluno2 = new Aluno("Marcos");

        curso.adicionarAluno(aluno1);
        curso.adicionarAluno(aluno2);

        System.out.println("==== COMPOSIÇÃO ====");

        Computador computador = new Computador("Inter Core I9");
        computador.ligar();

        System.out.println("==== DEPENDÊNCIA ====");
        Documento documento = new Documento("Contato");
        Impressora impressora = new Impressora();
        impressora.imprimir(documento);
    }
}
