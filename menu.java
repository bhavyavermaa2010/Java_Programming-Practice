import java.util.Scanner;

public class menu {
    public static void main(String args[]){
        Scanner sc= new scanner(System.in);
        int input;
        do{

           int marks=sc.nextInt();
           if(marks>=90 ){
                System.out.println("this is good");
            }
            else if(marks>=60 && marks<=89){
                System.out.println("this is also good");

            }
            else if  (marks>=0 &&  marks<=59){
                System.out.println("this is good as well");

            }
            else{
                System.out.println("invalid marks");
            }

        System.out.println("whether you want to continue if yes(1)is no(0)");
        input=sc.nextInt();
        
        } while(input==1)
    }
            

 }


    
    

