package ExerciciosGrafos;

import java.util.ArrayList;
import java.util.List;

public class Tarefa {
    private String nome;
    private int duracao;
    private List<Tarefa> dependencias;

    public Tarefa(String nome, int duracao) {
        this.nome = nome;
        this.duracao = duracao;
        this.dependencias = new ArrayList<>();
    }

    public String getNome() {
        return this.nome;
    }

    public int getDuracao() {
        return this.duracao;
    }

    public List<Tarefa> getDependencias() {
        return this.dependencias;
    }

    public void addDependencia(Tarefa tarefa) {
        dependencias.add(tarefa);
    }
}
