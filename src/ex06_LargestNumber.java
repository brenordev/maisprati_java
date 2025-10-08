// Exercício 06: Encontrar o maior número de um array

public class ex06_LargestNumber {
    public static void main(String[] args) {

        int [] vetor = new int[10];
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

        int max = vetor[0];

        for (int i = 0; i < vetor.length; i++) {
            if (vetor[i] > max) {
                max = vetor[i];
            }
        }
        System.out.println(vetor.length); // 10
    }
}
