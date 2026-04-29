package HASHMAP1.BASICHASH;

import java.util.HashMap;

public class Maps_STL {
    static void main() {
        HashMap<String, Integer> maps=new HashMap<>();
        maps.put("rohit",20);
        maps.put("satyam",23);
        maps.put("rahul",28);
        maps.put("akash",29);
//        System.out.println(maps);
//        System.out.println(maps.size());
//        System.out.println(maps.containsKey("rohit"));
//        System.out.println(maps.remove(20));
//        System.out.println(maps.remove("rohit"));
//        System.out.println(maps);
//        System.out.println(maps.get("rahul"));
//        System.out.println(maps.containsKey("rohit"));

        for(String key: maps.keySet()){
            System.out.print(key+" "+maps.get(key)+" ");
        }
    }
}
