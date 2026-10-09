import java.util.Scanner;

class UpdateElement{

    int index, value;
    

    //Array Initilization and Decleration
    int[] arr = {2,34,5,6,7,8,9,0,10};
    int size = arr.length;
    
    //Scanner Object sc
    Scanner sc = new Scanner(System.in);
    
    //Function to print array
    void printArray(int[] arr){
        for(int i = 0; i < size; ++i){
            System.out.println((i+1)+". Value : "+ arr[i]);
        }
    }

    void userInput(){
        //Taking Input and store the value
        System.out.print("Enter the index : ");
        index = sc.nextInt();
        index -= 1;
        if(index >= size || index < 0){
            System.out.println("Enter valid index in range");
            userInput();
            return; //stop the current function there
        }
        System.out.print("Enter the value : ");
        value = sc.nextInt();
    }
    public static void main(String[] arg){
        
        //Creating class object
        UpdateElement up = new UpdateElement();

        //Printing original array
        up.printArray(up.arr);

        //user Input
        up.userInput();

        //Modifing the value according to user
        up.arr[up.index] = up.value;

        //Print Updated array
        up.printArray(up.arr);

           
    }
}
