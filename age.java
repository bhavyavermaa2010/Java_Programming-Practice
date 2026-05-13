import java.util.*;
public class age {
    public static eligible(int age){
        if(age>=18){
            return 1;

        }
        else{
            return 0;
        
        }

    }
    public static void main(String[] args){
        Scanner sc=new scanner(System.in);
        int age=sc.nextInt();
        System.out.println(eligible(age));
    }
    
    
}
