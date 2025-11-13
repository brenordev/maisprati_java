package Collections;

import java.util.*;

public class ExemploCollections {
    public static void main(String[] args) {
        // Lista ordenada, permite elemento duplicado
        List<String> lista = new ArrayList<>();
        lista.add("Java");
        lista.add("Python");
        lista.add("C");
        lista.add("PHP");
        lista.add("Java");
        System.out.println("Lista: "+ lista );

        Set<String> conjunto = new HashSet<>(); // Não permite duplicação e não garante ordem dos elementos
        conjunto.add("Java");
        conjunto.add("Python");
        conjunto.add("C");
        conjunto.add("PHP");
        conjunto.add("Java");
        System.out.println("Conjunto: " + conjunto );

        Map<String, Integer> mapa = new HashMap<>(); // Associação entre chave/valor
        mapa.put("Java", 1);
        mapa.put("Python", 2);
        mapa.put("C", 3);
        mapa.put("Java", 4);
        System.out.println("Mapa: " + mapa );

        Queue<String> queue = new LinkedList<>(); // FIFO
        queue.add("Primeiro");
        queue.add("Segundo");
        queue.add("Terceiro");

        System.out.println(queue);

        Collection<String> colecao = new ArrayList<>();
        colecao.add("A");
        colecao.add("B");
        colecao.add("C");

        System.out.println(colecao.contains("A"));
        System.out.println(colecao.size());

        List<String> listaExemplo = new ArrayList<>();
        listaExemplo.add("Java");
        listaExemplo.add("Python");
        listaExemplo.add("C");
        System.out.println(listaExemplo.get(1));
        listaExemplo.remove(1);
        System.out.println(listaExemplo);

        // Streams
        List<Integer> numeros = Arrays.asList(1,2,3,4,5,6,7,8,9,10);

        int somaQuadradosPares = numeros.stream().filter(n -> n % 2 == 0).map(n -> n * n).reduce(0, Integer::sum);
        System.out.println(somaQuadradosPares);

        String[] nomes = {"Jucilei", "Gertrudes", "João"};
        for (String nome : nomes) {
            System.out.println(nome);
        }
    }
}
