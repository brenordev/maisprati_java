package oop.Relacionamento.Exercicio.GerenciamentoDeVeiculos;

public class SistemaGerenciamento {
    public static void main(String[] args) {
        Veiculo carro = new Carro("Toyota", "Etios", 2021);
        Veiculo moto = new Moto("Yamaha", "Fazer", 2012);

        Proprietario proprietario = new Proprietario("Juan", "rua do Juan");

        proprietario.adicionarVeiculo(carro);
        proprietario.adicionarVeiculo(moto);

        proprietario.exibirVeiculos();

        Servico servico1 = new Servico("Troca de óleo", 100.00);
        Servico servico2 = new Servico("Revisão geral de 10 mil", 500.00);

        Oficina oficina = new Oficina();
        oficina.adicionarServico(servico1);
        oficina.adicionarServico(servico2);

        oficina.listarServicos();

    }
}
