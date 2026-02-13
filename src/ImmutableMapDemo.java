import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class ImmutableMapDemo {
    public static void main(String[] args) {
        Map<String,Integer> map1 = new HashMap<>();
        map1.put("A",1);
        map1.put("B",2);
        Map<String,Integer> map2 = Collections.unmodifiableMap(map1);
        System.out.println(map2);
//        map2.put("C",3); throws exception as map2 sirf ek readable map hai, isme me values add nahi kar sakta.
//        problem ye hai ki me abhi bhi map1 ko modify kar sakta hu lekin.... to iska bhi solution hai
//        2 ways hai, Map.of karke and Map.ofEntries(Map.entry()) karke
        Map<String, Integer> map3 = Map.of("Shubham",98,"Mahruf",99);
//        map3.put("Ballu",89); this wont work now, immutable map aagaya ab
        Map<String, Integer> map4 = Map.ofEntries(Map.entry("Birju",10), Map.entry("Lilly", 76));
    }
}
