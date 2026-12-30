package Collection.Map;

import java.util.Map.Entry;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class demo {
    public static void main(String[] args) {
        Map<Integer, String> m = new HashMap<Integer, String>();

        m.put(1,"yash");
        m.put(2, "abcd");

        System.out.println(m);

        m.putIfAbsent(2, "hellow");
        m.putIfAbsent(3, "world");

        System.out.println(m);

        System.out.println(m.containsKey(2));
        System.out.println(m.containsKey(21));

        System.out.println(m.containsValue("yash"));

        Set<Integer> key = m.keySet();
        System.out.println(key);

        Collection<String> values= m.values();
        System.out.println(values);

        m.remove(3);

        Set<Entry<Integer,String>> entries = m.entrySet();
        System.out.println(entries);
    }
}
