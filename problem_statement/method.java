class parent{
    void show(){
        System.out.println("Parent class");
    }
class child extends parent{
        void childshow(){
            System.out.println("Child class with childshow method");
        }
    }
}
public class method{
    public static void main(String[]args){
        parent obj1=new child();
        obj1.show();
    }
}