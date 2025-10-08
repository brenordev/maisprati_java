public class Array {
    public static void main(String[] args) {
        int [] vetor = new int[10]; // Declaração de array inteiros com tamanho 10
        vetor[0] = 1;
        vetor[1] = 2;
        vetor[2] = 3;
        vetor[3] = 4;
        vetor[4] = 5;
        vetor[5] = 6;
        vetor[6] = 7;
        vetor[7] = 8;
        vetor[8] = 9;
        vetor[9] = 10;
        System.out.println("Elementos do Array: ");
            for (int i = 0; i < vetor.length; i++) {
                System.out.println(vetor[i]);

            }
        System.out.println(vetor.length);

        System.out.println("Soma dos elementos de um array");
            int soma = 0;
            for (int i = 0; i < vetor.length; i++) {
                soma += vetor[i];
            }
        System.out.println(soma);
    }
}
