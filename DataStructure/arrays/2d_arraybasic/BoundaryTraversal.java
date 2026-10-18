public class BoundaryTraversal {
    public static void printBoundary(int[][] matrix) {
        if (matrix == null || matrix.length == 0) return;

        int n = matrix.length; // Since it's a square matrix, rows = cols = n

        // Edge Case: 1x1 Matrix
        if (n == 1) {
            System.out.print(matrix[0][0] + " ");
            return;
        }

        // 1. Print Top Row (Left to Right)
        for (int j = 0; j < n; j++) {
            System.out.print(matrix[0][j] + " ");
        }

        // 2. Print Right Column (Top to Bottom)
        // Starts at index 1 to avoid printing the top-right corner twice
        for (int i = 1; i < n; i++) {
            System.out.print(matrix[i][n - 1] + " ");
        }

        // 3. Print Bottom Row (Right to Left)
        // Starts at n-2 to avoid printing the bottom-right corner twice
        for (int j = n - 2; j >= 0; j--) {
            System.out.print(matrix[n - 1][j] + " ");
        }

        // 4. Print Left Column (Bottom to Top)
        // Stops at index 1 to avoid printing the top-left corner twice
        for (int i = n - 2; i > 0; i--) {
            System.out.print(matrix[i][0] + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        int[][] matrix = {
            {1,  2,  3,  4},
            {5,  6,  7,  8},
            {9,  10, 11, 12},
            {13, 14, 15, 16}
        };

        System.out.println("Boundary Traversal:");
        printBoundary(matrix);
    }
}