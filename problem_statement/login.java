 import java.util.Scanner;
 class authentication{
    String username;
    String password;
    
    void login(String username,String password){
        this.username=username;
        this.password=password;
        if(username.equals("admin") && password.equals("java123") ){
            System.out.println("Login Successfull!!");
        }
        else{
            System.out.println("Invalid credentials");
        }
    }

}
public class login{
    public static void main(String[]args){
        String username;
        String password;
        Scanner sc=new Scanner(System.in);
        username=sc.next();
        password=sc.next();   
        authentication auth=new authentication();
        auth.login(username, password);
    }
}