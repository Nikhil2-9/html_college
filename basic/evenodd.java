import java.util.Scanner;
public class evenodd{
    public static void main(String[]args){
        Scanner sc= new Scanner(System.in);
        int num;
        num=sc.nextInt();
        if(num%2==0 || num%3==0){
        System.out.println("Even and divisble by 3");
        }  
        else if (num%2!=0 ||num%3==0){
            System.out.println(" Not Even but divisble by 3");
            
        }
        else{
            System.out.println(" LALALALA");
        }
    }

}