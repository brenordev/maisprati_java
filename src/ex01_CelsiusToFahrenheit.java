// Exercício 01: Conversão de Celsius para Fahrenheit

import java.util.Scanner;

public class ex01_CelsiusToFahrenheit {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double celsius = input.nextDouble();
        double fahrenheit = celsius * 1.8 + 32;
        System.out.println("Temperatura em Fahrenheit é: " + fahrenheit);
    }
}

// Código comentado
//Linha 01: Importação da classe Scanner do java.util, com essa classe facilita a leitura de dados do teclado, arquivos ou outras fontes de entrada e evita o uso de java.util.Scanner sempre que for criar um Scanner
