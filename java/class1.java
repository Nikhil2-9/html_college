    class student{
        // int id;
        // String name;
        // int roll;
public void display(int id,String name, int roll){
    // System.out.println(this.id+this.name+this.roll);
    System.out.println(id+name+roll);
}
}
public class class1{
    public static void main(String[]args){
        student s1=new student();
        s1.display(2,"Nikhil",24);
    }
}