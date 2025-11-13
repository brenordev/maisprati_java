package Collections.Exercicio;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        List<Funcionario> funcionarios = new ArrayList<>();
        funcionarios.add(new Funcionario("João", 3500, "Desenvolvedor Júnior", 23));
        funcionarios.add(new Funcionario("Maria", 4500, "Desenvolvedor Pleno", 25));
        funcionarios.add(new Funcionario("Jucilei", 7500, "Desenvolvedor Júnior", 30));
        funcionarios.add(new Funcionario("Adrian", 500, "Vampiro", 1000));
        funcionarios.add(new Funcionario("Alucard", 13500, "Elfo", 2000));
        funcionarios.add(new Funcionario("Cloud", 1500, "Souldier", 23));
        funcionarios.add(new Funcionario("Arthur Morgan", 15000, "Fora da Lei", 33));
        funcionarios.add(new Funcionario("Peter Park", 1500, "Fotógrafo", 23));
        funcionarios.add(new Funcionario("Bruce", 23500, "CEO", 40));
        funcionarios.add(new Funcionario("Mary Jaine", 2000, "Atriz", 23));

        // 1) Filtre e exiba os nomes e cargos dos funcionários com mais de 30 anos.
        System.out.println("Funcionários com mais de 30 anos: ");
        funcionarios.stream().filter(f-> f.getIdade() >= 30).forEach(f -> System.out.println(f.toString()));

        // 2) Ordene os funcionários por salário em ordem crescente e exiba os nomes e salários.
        System.out.println("\nFuncionário ordenados por salário: ");
        funcionarios.stream()
                .sorted(Comparator.comparingDouble(Funcionario::getSalario)) // Ordena os elementos
                .forEach(f -> System.out.println(f.getNome() + " - " + f.getSalario())); // Aplica uma função

        // 3) Calcule e exiba a média salarial dos funcionários.
        double mediaSalarial = funcionarios.stream()
                .mapToDouble(Funcionario::getSalario)
                .average()
                .orElse(0.0);
        System.out.println("Média salarial dos funcionários é: Dinheiros$ " + mediaSalarial);

        long totalAcima4000 = funcionarios.stream()
                .filter(f -> f.getSalario() > 4000) //Filtra os elementos com base em uma condição
                .count(); // Conta os números

        System.out.println("\nTotal de funcionários com sálario superior a R$ 4000: " + totalAcima4000);

        List<String> nomes = funcionarios.stream()
                .map(Funcionario::getNome)// Tranforma os elementos
                .collect(Collectors.toList()); // Tranforma os elementos em uma outra coleção
        System.out.println("Nome dos funcionários: " + nomes);
        nomes.forEach(System.out::println);
    }
}
