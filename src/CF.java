import java.util.ArrayList;
import java.util.Collections;

public class CF {
    public static void main(String[] args) {
        ArrayList<Integer> list= new ArrayList<>();
        list.add(1);
        list.add(10);
        list.add(69);
        list.add(2);

        Collections.sort(list);
        list.sort(null);


        System.out.println(list);

//        list.remove(Integer.valueOf(10));

//        List<Integer> list7 =List.of(1,2,3,4,5,6,7);
//
//        list.addAll(list7);
//        System.out.println(list);

//        List<String> list = new ArrayList<>();
//
//        List<String> list1 = Arrays.asList("Monday", "Tuesday");
//
//        String[] array = {"Apple", "Banana", "Cherry"};
//        List<String> list2 = Arrays.asList(array);







//        System.out.println(list.get(0));
//        System.out.println(list.size());
//        for(int i = 0; i< list.size(); i++){
//            System.out.print(list.get(i));
//        }
//        for(int x : list){
//            System.out.println(x);
//        }
//        list.remove(2);
//        list.add(2,50);
//        list.set(1, 50);
//        System.out.println(list);

    }
}
