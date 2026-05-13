import java.io.IOException;
import java.util.*;
public class odd
 {
    public static void Printsum(int n) throws IOException
    {
        int sum =sc.nextInt();
        for( int i=1;i<=n;i++)
        {
            if( i% 2 != 0);
            sum=sum+i;
    
        }
    }
    System.out.println(sum);
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        Printsum(n);
    }
    return 0;
}
