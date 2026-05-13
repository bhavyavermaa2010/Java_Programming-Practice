import java.util.*;
public class Integers {
    public void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter two integers");
        int n=sc.nextInt();
        int m=sc.nextInt();
        int add=n+m;
        int subtract=n-m;
        double divide=n/m;
        int product=n*m;
        System.out.println("the addition of integers="+add);
        System.out.println("the subtraction of integers="+subtract);
        System.out.println("the division of integers="+divide);
        System.out.println("the product of integers="+product);
    }
}
