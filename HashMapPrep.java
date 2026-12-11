
import java.util.*;

public class HashMapPrep
{
    public static void main(String[] args) {
        HashMap<String,Integer>map=new HashMap<>();
        map.put("India", 120);
        map.put("US", 30);
        map.put("china", 150);
        System.out.println(map);
        map.put("China", 180);

        //Search
        if(map.containsKey("China")){
            System.out.println("Present");
        }else{
            System.out.println("Not Present");
        }
        //Searching Key with values
        for (Map.Entry<String,Integer>e : map.entrySet()) {
            System.out.println(e.getKey() + ":" + e.getValue());
        }
    }
}