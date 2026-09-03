import java.util.Scanner;

public class NumberCheck{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        int num;
        num=sc.nextInt();
        //num is divisble by 2
        if(num%2==0){
            System.out.println("even");
        }
        else{
            System.out.println("odd");
        }
        //num is divisble by 3
        if(num%3 == 0){
            System.out.println(num + "is divisible by 3");
        }
        else{
            System.out.println(num + "is not divisible by 3");
        }
    }
    
}