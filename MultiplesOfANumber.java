import java.util.Scanner;
class MultiplesOfANumber 
{
    public static void main(String[] args) 
    {
        Scanner scan = new Scanner(System.in);
        int n=scan.nextInt();
        
        for(int i=1; (n*i)<=1000;i++)
        {
            System.out.println(n*i);
        }        
    }
}

