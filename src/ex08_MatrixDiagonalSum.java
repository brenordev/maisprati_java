public class ex08_MatrixDiagonalSum {
    public static void main(String[] args) {
        int primary = 0;
        int secondary = 0;

        int[][] matrix = {
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}
        };

        for (int i = 0; i < matrix.length; i++) {
            System.out.println(matrix[i]);
            primary += matrix[i][i];
            secondary += matrix[i][matrix.length - 1 - i];
        }

        System.out.println("Soma da diagonal principal: " + primary);
        System.out.println("Soma da diagonal secundária: " + secondary);
    }
}
