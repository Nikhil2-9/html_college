import java.util.Scanner;
public class traingle{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter first side of traingle\n");
        int a=sc.nextInt();
        System.out.println("Enter Second side of traingle\n");
        int b=sc.nextInt();
        System.out.println("Enter Third side of traingle\n");
        int c=sc.nextInt();
        int sum= a+b+c;
        if(sum==180){
            System.out.println("Valid");

        }
        else{
            System.out.println("Invalid");
        }
    }
}