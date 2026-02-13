import java.util.Map;

public class IdentityHashMap {
    public static void main(String[] args) {
        String key1 = new String("key");
        String key2 = new String("Key");
        System.out.println(System.identityHashCode(key1));
        System.out.println(System.identityHashCode(key2));
       // System.out.println(key1.hashCode());
       // System.out.println(key2.hashCode());
        Map<String, Integer> map = new java.util.IdentityHashMap<>();
        // in hashmap we have hashcode and equals method, isme string value ka hashcode banega jo ki key hai
        //identity hash map ko object class ke andar jo hashcode hai (memory address wala wo use hoga)
        //humne new keyword ka use karke 2 strings create kare isiliye idhashmap works
        //Identityhashcode and == are used in idhashmap
        map.put(key1, 1); // key, 1
        map.put(key2, 2); //key, 2
        System.out.println(map);
    }
}
