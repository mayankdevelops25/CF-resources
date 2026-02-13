import java.util.Arrays;
import java.util.LinkedList;

public class Test {
    public static void main(String[] args) {
        LinkedList<Integer> linkedlist = new LinkedList<>();
        linkedlist.add(1);
        linkedlist.add(2);
        linkedlist.add(3);
//        linkedlist.get(2);
//        System.out.println(linkedlist.get(2));
        linkedlist.addFirst(0);
        linkedlist.addLast(4);
//        linkedlist.getFirst();
//        linkedlist.getLast();
        System.out.println(linkedlist);
//        linkedlist.removeIf(x-> x % 2 == 0);

        LinkedList<String> animals = new LinkedList<>(Arrays.asList("Cat","Dog","Elephant"));
        LinkedList<String> animalsToRemove = new LinkedList<>(Arrays.asList("Dog", "Amba"));
        animals.removeAll(animalsToRemove);
        System.out.println(animals);

    }
}























//ya to hum ye outdated tareeka kare use
//    public static void main(String[] args) {
//        Node node1 = new Node();
//        Node node2 = new Node();
//        node2.value = 2;
//        node1.value = 1;
//        node1.next = node2;
//        node2.next = null;
//    }
//
//}
//
//class Node{
//    //ek to integer hai humare paas
//    public int value;
//    //ek ye reference hai (to the next node)
//    public Node next;
//}
