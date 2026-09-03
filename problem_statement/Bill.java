import java.util.Scanner;
public class Bill{
    public static void main(Strinh[]args){
        Scanner sc=new Scanner(System.in);
        int data, remaining_data;
        int amt;
        System.out.println("Enter the total data used!!");
        data=sc.nextInt();
        if(data<=100){
            amt=100*2;

        }
        elseif(data<=200){
            remaining_data=data-100;
            amt=(100*2)+(remaining_data*3);
            
        }
        elseif(data)
    }
}