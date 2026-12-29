package Collection.List;
// import java.util.*;
import java.util.List;
import java.util.ArrayList;

public class Arraylist {
    public static void main(String[] args) {
        
    List l = new ArrayList();
    l.add(100);
    l.add("Hello");
    l.add("true");
    l.add(123.43);
    l.add(100);

    for(int i =0; i<l.size(); i++){
        System.out.println(l.get(i));
    }
}
}
