package Collection.Set;

import java.util.HashSet;
import java.util.Set;
import java.util.TreeSet;

public class Collection {
    public static void main(String[] args) {
        // Set<Setemp> s = new HashSet<Setemp>();
                Set<Setemp> s = new TreeSet<Setemp>();

         
        Setemp e1 = new Setemp("yash ", 50000);
        Setemp e2 = new Setemp("mayur", 60000);
        Setemp e3 = new Setemp("yash ", 50000);
        Setemp e4 = new Setemp("ritesh", 60000);

        s.add(e1);
        s.add(e2);
        s.add(e3);
        s.add(e4);

        System.out.println(s);
    
    }
    
}
