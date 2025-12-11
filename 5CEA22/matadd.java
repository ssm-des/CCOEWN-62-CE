 class MatrixAddition {
    public static void main(String[] args) {
        int[][] matrixA = {
            {1, 2, 4},
            {4, 2, 1},
            {2, 8, 6}
        };

        int[][] matrixB = {
            {1, 2, 4},
            {4, 2, 1},
            {7, 6, 6}
        };

        int[][] result = new int[3][3];

        
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                result[i][j] = matrixA[i][j] + matrixB[i][j];
            }
        }

        
        System.out.println("Resultant Matrix:");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(result[i][j] + " ");
            }
            System.out.println();
        }
    }
}
