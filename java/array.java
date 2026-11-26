
import java.util.*;

public class Main {
    public static void main(String[] args) {

        
        ArrayList<Integer> list = new ArrayList<>();
        list.add(10);
        list.add(20);
        list.add(30);

        System.out.println("Original ArrayList: " + list);

        Stack<Integer> stack = new Stack<>();
        for (int item : list) {
            stack.push(item);
        }
        System.out.println("Stack: " + stack);
        ArrayList<Integer> newList = new ArrayList<>();
        while (!stack.isEmpty()) {
            newList.add(stack.pop());
        }
        System.out.println("New ArrayList: " + newList);
    }
}
