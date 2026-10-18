//A 2D array stores elements arranged in rows and columns.
//DSA insight: Many matrix problems are just variations of traversal. 
//Once you can control row and column indices confidently,
//you can move on to diagonal traversal,
//boundary traversal, spiral traversal, and matrix search.


class InitilizationTwoDimensionArray{
    public static void main(String[] arg){
        //Decleration
        int[][] matrix;  //first[] = outer array of rows {row}, Second[] = row's array of elements{column}
        

        //This creates an outer array with three row references, but each row is initially null.
        // You must create the individual rows before accessing their elements.
        int[][] matrix = new int[3][];
        //We will use this concept later when learning jagged arrays.

        //Initialize directly
        int[][] matrix = {
            {1,2,3},
            {4,5,6},
            {7,8,9}
        };
        //This creates a 3 × 3 array.

        //Create first, then assign
        int[][] matrix = new int[2][3];

        matrix[0][0] = 10;
        matrix[0][1] = 20;
        matrix[0][2] = 30;

        matrix[1][0] = 40;
        matrix[1][1] = 50;
        matrix[1][2] = 60;

        //Finding rows, columns, and total elements
        int[][] matrix = new int[3][4];

        System.out.println(matrix.length);    // 3 rows
        System.out.println(matrix[0].length); // 4 columns in row 0


        //Total number of elements in an array
        int total = 0;

        for (int[] row : matrix) {
            total += row.length;
        }

        System.out.println(total);

        //Enhence Loop
        for (int[] row : matrix) {
            for (int value : row) {
                System.out.print(value + " ");
            }
            System.out.println();
        }

        //This is a valid 2D array in Java, even though its rows have different lengths.
        //This is called a jagged array (or ragged array).
        int[][] matrix = {
            {1, 2, 3},
            {4, 5},
            {6, 7, 8, 9}
        };
    }
}