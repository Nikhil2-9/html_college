import java.util.Scanner;
public class rev{
    public static void main(String[]agrs){
    System.out.println("ENter the number to be reserved");
    Scanner sc=new Scanner(System.in);
    int digit;
    int sum=0;
    int rev=0;
    int n=sc.nextInt();
    while(n>0){
        digit=n%10;
        // sum=sum+digit;
        rev=rev*10+digit;
        int temp=n/10;

    }
System.out.println("Reverse of a number is : " +rev);
if(rev==n){
    System.out.println("Palindrone");
}
else{
    System.out.println("Not a plaindrome");
}
}
}