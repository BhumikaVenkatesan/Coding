import java.util.Scanner;
class Pattern2 {
    public static void main(String[] args) {
     Scanner obj=new Scanner(System.in);
     int n=obj.nextInt();
     int k=n;
     for(int i=1;i<=n;i++,k--)
     {
         int p=k;
         for(int j=1;j<=n-i+1;j++)
         {
             System.out.print(p);
             p--;
         }
         System.out.println();
     }
    }
}