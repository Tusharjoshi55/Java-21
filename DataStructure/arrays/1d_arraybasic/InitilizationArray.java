//Initilizing Array

class InitilizationArray{
    public static void main(String[] arg){
        //Array initilization but not point to any memory location.  Declaring an array variable does not create the array itself
        //int[] arr = new int[3];
        
        int[] arr = {10, 20, 30, 40, 50}; //Initilize and assignment

        //Create first and assigned then
        int[] arr1 = new int[3];
        arr1[0] = 3;
        arr1[1] = 2;
        arr1[2] = 1;


        // length function
        // Arrays use arr.length.
        // Strings use str.length().
        // Collections such as ArrayList use list.size().

        System.out.println("Lenght of array : "+ arr1.length);

        System.out.println("3rd position element : "+arr1[0]);


        

        //using standard for loop
        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i]);
        }
        System.out.println("\n\n\n\n\n");
        //Enhance For loop
        for (int value : arr) {
            System.out.println(value);
        }




        //How arrays work in Java
        //The Stack Frame (Compile-Time Management)
            //• Holds local variables, including arr.
            //• Allocates a fixed size for the reference pointer (typically 32-bit or 64-bit depending on the OS and Compressed OOPs configuration).
        //The Heap Object (Runtime Management)     
            //The object allocated on the heap is structurally complex and contains more than just your data:
            //1. Object Header (Metadata): Contains the Mark Word (identity hashcode, locking states) and the Klass Word (pointing to the array's class metadata, like [I for an int array).
            //2. Length Field: A dedicated 4-byte integer slot that explicitly stores the array size (5). This powers the .length property.
            //3. Primitive Payload: The actual sequential block where 0, 1, 2, 3, and 4 are stored.
    }
}