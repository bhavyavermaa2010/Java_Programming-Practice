import java.util.*;

public class average {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the numbers");
        int n=sc.nextInt();
        int m=sc.nextInt();
        int o=sc.nextInt();
        int avg=(n+m+o)/3;
        System.out.println("the average of three numbers are",avg);
    }
    
}
