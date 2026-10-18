public class SearchInThreeDimensionArray{

    void searchElement(int[][][] matrix, int target){
        int layer = matrix.length;
    
        boolean check = false;
        for(int i = 0; i < layer; i++){
            //for matrix
            for(int j = 0; j < matrix[i].length; j++){
                for(int k = 0; k < matrix[i][j].length;k++){
                    if(matrix[i][j][k] ==  target){
                        System.out.println("Found");
                        System.out.println("i : "+i);
                        System.out.println("j : "+j);
                        System.out.println("k : "+k);
                        check = true;
                    }
                }

            }
        }
        if(!check){
            System.out.println("not found");
        }


    }
    public static void main(String[] arg){
        int[][][] arr = {
            { // Floor 0
                {1, 5, 9, 13},   // Row 0
                {2, 6, 10, 14}   // Row 1
            },
            { // Floor 1
                {3, 7, 11, 15},  // Row 0
                {4, 8, 12, 16}   // Row 1
            },
            { // Floor 2
                {20, 30, 40, 50}, // Row 0
                {60, 70, 80, 99}  // Row 1 (Target is hidden here!)
            }
        };

        int target = 99;

        SearchInThreeDimensionArray ad = new SearchInThreeDimensionArray();
        ad.searchElement(arr,target);

    }
}