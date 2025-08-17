import java.util.Scanner;
class Triangle {
    public static void main(String[] args) 
    {
        Scanner scan = new Scanner(System.in);
        int n1=scan.nextInt();
        int n2=scan.nextInt();
        int n3=scan.nextInt();
        int sum=n1+n2+n3;
        if(sum==180)
        {
            System.out.println("Triangle can be formed");    
        }
        else
        {
            System.out.println("Triangle can't be formed");
        }    
    }
}