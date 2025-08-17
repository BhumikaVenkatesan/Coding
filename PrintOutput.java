import java.util.Scanner;
class PrintOutput {
    public static void main(String[] args) 
    {
        Scanner scan = new Scanner(System.in);
        int n=scan.nextInt();
        scan.nextLine();
        String st=scan.nextLine();
        char c= scan.next().charAt(0);
        System.out.println(n);
        System.out.println(st);
        System.out.println(c);
    }
}