// Student Grade Calculator

// 

// Input marks for:            Calculate:          Example:
//                                                 90+       A+
// Database                    Total               80-89     A
// Computer Networks           Percentage          60-69     C  
// Operating Systems           Grade               50-59     D
// Mathematics                                     <50       F
// Java   




import java.util.Scanner;
import java.util.HashMap;
import java.util.Map;

class StdGradeCalculator{
    private int[] marks = new int[5];
    private String[] subjects = {"Database", "Computer Network", "Mathematic", "Java", "Operating System"};
    private int total = 0;
    private double percentage = 0.0;

    Scanner sc = new Scanner(System.in);

    public static void clrscr() {
        try {
            new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
        } catch (Exception e) {
            // Fallback: prints 50 blank lines if the command fails
            for(int i = 0; i < 50; i++) System.out.println(); 
        }
    }
    
    void SubjectMarks(){
        System.out.println("---------------Enter Student Marks---------------");
        for(int i = 0 ; i < 5 ; ++i){
            System.out.print((i+1) +". "+ subjects[i] + " : ");
            marks[i] = sc.nextInt();
        }
        Total(marks);
        
        m
    }



    int Total(int[] marks){
        
            for(int mark : marks){
                total += mark;
            } 
            return total;
        
    }

    double Percentage(){
        percentage = total/5;
        return percentage;
    }

    void Grade(){
        double per = Percentage();

        if (per >= 90) {
            System.out.println("Grade : +A");
        } else if (per >= 80) {
            System.out.println("Grade : A");
        } else if (per >= 70) {
                System.out.println("Grade : B");
        } else if (per >= 60) {
            System.out.println("Grade : C");
        } else if (per >= 50) {
            System.out.println("Grade : D");
        } else if (per >= 0) {
            System.out.println("Grade : F");
        } else {
            System.out.println("Fill marks first");
        }
    }

  



    public static void main(String[] args){
        StdGradeCalculator std = new StdGradeCalculator();
        boolean running = true;

        std.SubjectMarks();
        while(running){
            
            System.out.println("\n\nEnter Your choice ");
            System.out.println("1. Total Marks ");
            System.out.println("2. Percentage ");
            System.out.println("3. Garde ");
            System.out.println("4. Edit Subject marks ");
            System.out.println("5. Exit ");

            int choice = std.sc.nextInt(); 

            switch(choice){
                case 1 ->{
                    System.out.println("Total Marks : "+ std.total);
                    break;
                }
                case 2 ->{
                    System.out.println("Percentage :"+ std.Percentage());
                    break;
                }
                case 3 ->{
                    std.Grade();
                    break;
                }
                case 4 ->{
                    std.SubjectMarks();
                    break;
                }
                case 5 ->{
                    running = false;
                    break;
                }
                default ->{
                    System.out.println("enter valid choice !!");
                }
            }
            
        }
    }
}