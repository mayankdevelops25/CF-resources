import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

public class LinkedHashMapDemo {
    public static void main(String[] args) {
        LinkedHashMap<String, Integer> linkedHashMap = new LinkedHashMap<>(11,0.3f, true); //stores data in double linkedlist
        //HashMap<String, Integer> hashMap = new HashMap<>();
        linkedHashMap.put("Orange",10);
        linkedHashMap.put("Apple",20);
        linkedHashMap.put("Guava",13);

//humne access order ko upar true set kara hai, basically isse ho ye raha hai ki jo cheez access ho rahi hai wo list ke aakhri me jaake store ho rahi, by default ye false hi rehta hai (LRU CACHE)
        linkedHashMap.get("Apple");
        linkedHashMap.get("Orange");
        System.out.println(linkedHashMap);
//isme order maintain rahega
        for(Map.Entry<String, Integer> entry: linkedHashMap.entrySet()) {
            System.out.println(entry.getKey()+": "+ entry.getValue());
       }

//convert hashmap to linkedhashmap
        HashMap<String, Integer> hashMap = new HashMap<>();
        LinkedHashMap linkedHashMap1 = new LinkedHashMap<>(hashMap);

//hashmap iteration, isme items order me nahi milengi output me
//        for(Map.Entry<String, Integer> entry: hashMap.entrySet()) {
//            System.out.println(entry.getKey()+": "+ entry.getValue());
//        }

    }
}
