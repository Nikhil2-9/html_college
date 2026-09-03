import java.util.Scanner;
public class water{
    public static void main(String[]args){
        
        int litr;
        char plan_code;
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the plan code");
        plan_code=sc.next().charAt(0);
        System.out.println("Enter the liter of water");
        litr=sc.nextInt();
        switch(plan_code){
            case 'S':
                System.out.println("Total water bill is: "+ (litr*15));
                break;
            case 'C':
                System.out.println("Total water bill is: "+ (litr*30));
                break;
            case 'I':
                System.out.println("Total water bill is: "+ (litr*50));
                break;    
            default:
                    System.out.println("invalid code");


        }
    }
}