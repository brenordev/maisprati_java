package oop.Relacionamento.Exercicio.GerenciamentoDeVeiculos;
// Implemente um sistema de gerenciamento de veículos e seus proprietários. O sistema deve utilizar os conceitos de
// associação, agregação, composição, herança, polimorfismo e dependência

public abstract class Veiculo {

    protected String marca;
    protected String modelo;
    protected int ano;

    public Veiculo(String marca, String modelo, int ano) {
        this.marca = marca;
        this.modelo = modelo;
        this.ano = ano;
    }

    public void exibirInformacoes() {
        System.out.println("Marca: " + marca);
        System.out.println("Modelo: " + modelo);
        System.out.println("Ano: " + ano);
    }

    public abstract void tipoVeiculo();
}


