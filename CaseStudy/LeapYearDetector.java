// 4. Leap Year Detector
// Determine whether a year is a leap year.
// Then extend it:
// Given two years, print all leap years between them.


//year divisible by century are not leap year
//year divisible by 400 are leap year
//year divisible by 4 is leap year
//every 128 years, the calendar gain 1 full extra day because we are adding to much time.


import java.util.Scanner;


class LeapYearDetector{
    int year, startYear, endYear;
    Scanner sc = new Scanner(System.in);

    void getYear(){
        System.out.print("Enter Year you want to check : ");
        year = sc.nextInt();
    }

    void checkLeapYear(){
        getYear();
        if((year%4) == 0.0){
            if((year % 400) == 0){
                 System.out.println("Leap Year");
            }
            else{
                System.out.println("Not a leap year");
            }
        }
        else{
            System.out.println("Not a leap year");
        }
    }

    void getYearRange(){
        System.out.println("Enter Starting year (2024) : ");
        startYear = nextInt();
        System.out.println("Enter Ending year (2060) : ");
        endYear = nextInt();
    }

    void checkLeapYearBetween(){
        getYearRange();

        while(true){
            if( startYear%4 == 0 && startYear%400 == 0 && startYear )
        }
    }

    void menu(){
        boolean running = true;

        while(running){
            System.out.println("------------------------------- Choice -------------------------------");
            System.out.println("1. Check leap year ");
            System.out.println("2. Check leap year between years ");
            System.out.println("3 Exit");
            System.out.println("Enter Your choice : ");
            int choice = sc.nextInt();

            switch(choice){
                case 1->{
                    checkLeapYear();
                    break;
                }
                case 2->{
                    CheckLeapYearBetween();
                    break;
                }
                case 3->{
                    running = false;
                    break;
                }
                default->{
                    System.out.println("Enter a valid choice !!");
                }
            }
        }
    }

    public static void main(String[] arg){
        LeapYearDetector ld = new LeapYearDetector();
        ld.getYear();
        ld.checkLeapYear();
    }
}


