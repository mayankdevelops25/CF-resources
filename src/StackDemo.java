import java.util.LinkedList;
import java.util.Stack;

//stack is a general term jo kaafi tarah se implement ho sakta hai

public class StackDemo {
    public static void main(String[] args) {
        Stack<Integer> stack = new Stack<>();
        stack.push(1);
        stack.push(2);
        stack.push(3);
        stack.push(4);
        stack.push(5);
        System.out.println(stack);
        stack.pop();
        System.out.println(stack);
        Integer peek = stack.peek();
        System.out.println(peek);
        System.out.println(stack.isEmpty());
        System.out.println(stack.size());

        //stack me aap vector ke methods bhi use kar sakte hai

        //using LL as stack
        LinkedList<Integer> linkedList = new LinkedList<>();
        linkedList.addLast(1);
        linkedList.addLast(2);
        linkedList.addLast(3);
        linkedList.getLast();//peek
        linkedList.removeLast();//pop
        linkedList.size();
        linkedList.isEmpty();
    }
}
