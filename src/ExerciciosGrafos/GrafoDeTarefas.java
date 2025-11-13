package ExerciciosGrafos;

import java.util.*;

public class GrafoDeTarefas {
    private Map<String, Tarefa> tarefas;

    public GrafoDeTarefas() {
        this.tarefas = new HashMap<>();
    }

    public void adicionarTarefa(Tarefa tarefa) throws TarefaNaoEncontradaExeption{
        if (tarefas.containsKey(tarefa.getNome())) {
            throw new TarefaNaoEncontradaExeption("A tarefa " + tarefa.getNome() + " já existe.");
        }
    }

    public int calcularDuracaTotal(String nomeTarefa) throws TarefaNaoEncontradaExeption, DependenciaCircularExeption{
        Tarefa tarefa =  tarefas.get(nomeTarefa);
        if (tarefa == null) {
            throw new TarefaNaoEncontradaExeption("Tarefa " + nomeTarefa + "não enconctrada.");
        }

        Set<Tarefa> tarefasVisitadas = new HashSet<>();
        return calcularDuracaTotalRecursivo(tarefa, tarefasVisitadas);
    }

    private int calcularDuracaTotalRecursivo(Tarefa tarefa, Set<Tarefa> tarefasVisitadas) throws DependenciaCircularExeption {
        if (tarefasVisitadas.contains(tarefa)) {
            throw new DependenciaCircularExeption("Dependência circular detectada envolvendo tarefa." + tarefa.getNome());
        }

        tarefasVisitadas.add(tarefa);
        int duracaoTotal = tarefa.getDuracao();

        for(Tarefa dependente : tarefa.getDependencias()) {
            duracaoTotal += calcularDuracaTotalRecursivo(dependente, tarefasVisitadas);
        }

        tarefasVisitadas.remove(tarefa);

        return duracaoTotal;


    }
        public List<Tarefa> listarTarefasComDuracaoSuperiorA(int duracaoMinima) {
            return tarefas.values().stream().filter(tarefa -> tarefa.getDuracao() > duracaoMinima).toList();
        }
}
