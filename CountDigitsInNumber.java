import java.util.Scanner;
public class CountDigitsInNumber 
{
    public static void main(String args[])
    {
        Scanner obj = new Scanner(System.in);
        int n=obj.nextInt();
        int rem=0,cnt=0;
        while(n>0)
        {
            rem=n%10;
            cnt++;
            n=n/10;

        }
        System.out.println(cnt);
    }
    
}
