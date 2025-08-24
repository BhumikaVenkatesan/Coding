import java.util.Scanner;
class Pattern4 {
    public static void main(String[] args) {
     Scanner obj=new Scanner(System.in);
     int n=obj.nextInt();
     int p=1;
     for(int i=1;i<=n;i++,p++)
     {
         for(int j=1;j<=i;j++)
         {
             System.out.print(p+" ");
         }
         System.out.println();
     }
    }
}