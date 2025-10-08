import java.util.Arrays;

public class ex07_AddElementToArray {
    public static void main(String[] args) {
        int[] vetor = {1,2,3,4,5,6,7,8,9,10};
        System.out.println("Vetor original: " + Arrays.toString(vetor));

        int[] newVetor = new int[vetor.length + 1];
        for (int i = 0; i < vetor.length; i++) {
            newVetor[i] = vetor[i];
        }

        newVetor[vetor.length] = -1;
        System.out.println("Novo vetor: " + Arrays.toString(newVetor));

        // Matriz bidimensional
        int[][] matrix = {
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}
        };

        System.out.println("Elementos da matriz:");
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++){
                System.out.println(matrix[i][j]);
            }
        }
    }
}
