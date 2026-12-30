package Collection.Map;

import java.util.HashMap;
import java.util.Map;

public class MapMethodsdemo {

    public static void main(String[] args) {
        
        Map<Integer, String> m = new HashMap<>();

        // 1. put(k, v)
        m.put(1, "Yash");
        m.put(2, "Amit");
        m.put(3, "Rahul");
        System.out.println("Map: " + m);

        // 2. putIfAbsent(k, v)
        m.putIfAbsent(1, "Sagar"); // taknar nahi, 1 aadhi aahe
        m.putIfAbsent(4, "Sagar"); // takel
        System.out.println("putIfAbsent nantar: " + m);

        // 3. get(k)
        System.out.println("get(2): " + m.get(2));
        System.out.println("get(5): " + m.get(5)); // key nahi, mhanun null

        // 4. containsKey(k)
        System.out.println("containsKey(3): " + m.containsKey(3));

        // 5. containsValue(v)
        System.out.println("containsValue(Amit): " + m.containsValue("Amit"));

        // 6. size()
        System.out.println("size: " + m.size());

        // 7. isEmpty()
        System.out.println("isEmpty: " + m.isEmpty());

        // 8. keySet()
        System.out.println("keySet: " + m.keySet());

        // 9. values()
        System.out.println("values: " + m.values());

        // 10. entrySet()
        System.out.println("entrySet: " + m.entrySet());

        // entrySet var loop
        for (Map.Entry<Integer, String> e : m.entrySet()) {
            System.out.println(e.getKey() + " -> " + e.getValue());
        }

        // 11. remove(k)
        m.remove(2);
        System.out.println("remove(2) nantar: " + m);

        // 12. clear()
        m.clear();
        System.out.println("clear nantar: " + m);
        System.out.println("isEmpty: " + m.isEmpty());
    }
}
    
