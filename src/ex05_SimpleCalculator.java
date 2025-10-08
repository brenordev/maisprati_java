//Exercício 05: Calculadora simples

import java.util.Scanner;

public class ex05_SimpleCalculator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Digite um número: ");
        int number1 = input.nextInt();

        System.out.println("Digite outro número ");
        int number2 = input.nextInt();

        System.out.println("Digite um número para selecionar a operação que deseja:\n1 - Soma\n2 - Subtração\n3 - Multiplicação\n4 - Divisão");
        int operation = input.nextInt();

        int result;
        switch (operation) {
            case 1:
                result = number1 + number2;
                System.out.println(number1 + " + " + number2 + " é igual a " + result);
                break;
            case 2:
                result = number1 - number2;
                System.out.println(number1 + " - " + number2 + " é igual a " + result);
                break;
            case 3:
                result = number1 * number2;
                System.out.println(number1 + " * " + number2 + " é igual a " + result);
                break;
            case 4:
                result =  number1 / number2;
                System.out.println(number1 + " / " + number2 + " é igual a " + result);
                break;
            default:
                System.out.println("Erro");
        }

        // RESOLUÇÃO DO PROFESSOR

        System.out.println("Digite um número: ");
        double num1 = input.nextDouble();
        System.out.println("Digite o segundo número: ");
        double num2 = input.nextDouble();
        System.out.println("Digite um operador (+, -, /, *):");
        char operator = input.next().charAt(0);
        double resultado = 0;

        switch (operator) {
            case '+':
                resultado = num1 + num2;
                break;
            case '-':
                resultado = num1 - num2;
                break;
            case '/':
                if (num2 != 0) {
                resultado = num1 / num2;
            } else {
                System.out.println("Erro: Divisão por zero não permitida!");
            }
                break;
            case '*':
                resultado = num1 * num2;
                break;
            default:
                System.out.println("Operador inválido!");
                break;
        }
        System.out.println("Resultad0: " + resultado);
    }
}




