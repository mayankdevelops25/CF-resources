import java.util.NavigableMap;
import java.util.SortedMap;
import java.util.TreeMap;

public class SortedMapDemo {
    public static void main(String[] args) {
        SortedMap<Integer, String> map = new TreeMap<>();
        map.put(89, "Vivek" );
        map.put(99, "Kattu" );
        map.put(77, "Battu" );
        map.put(91, "Lattu" );
        System.out.println(map);
        //alag alag likh
//        System.out.println(map.firstKey());
//        System.out.println(map.lastKey());
//        System.out.println(map.headMap(91));
//        System.out.println(map.tailMap(91));
//        System.out.println(map.subMap(78,91));

        NavigableMap<Integer, String> navigableMap = new TreeMap<>();
        navigableMap.put(1,"One");
        navigableMap.put(5,"Five");
        navigableMap.put(3,"Three");
        System.out.println(navigableMap);
        System.out.println(navigableMap.lowerKey(4));
        System.out.println(navigableMap.ceilingKey(3));
        System.out.println(navigableMap.higherEntry(1));
    }
}
