import java.util.*;

public class collectioninterfaceBasics {
    public static void main(String[] args){
        List<String> list = new ArrayList<>();
        
        list.add("Java");
        list.add("Python");
        list.add("Java");
        list.add("JavaScript");
        System.out.println("List : " + list);

        //get(i), set(i, x), indexOf(x),subList(a, b)
        System.out.println("get(1)          :" + list.get(1));
        list.set(2, "Go");
        System.out.println("After set(2, Go)     :"+ list.set(2,"Go"));
        System.out.println("Index of (Go)       : "+ list.indexOf("Go"));
        System.out.println("Sublist (1,3)       : " + list.subList(1, 3));
        

        //contains(), size(), remove(), isEmpty(), clear()
        System.out.println("Contains Java       :"+ list.contains("Java"));
        System.out.println("size()   :"+ list.size());
        list.remove("Python");
        System.out.println("After remove        :"  +list);
        list.clear();
        System.out.println("IsEmpty     :" + list.isEmpty());


        Set<String> set = new HashSet<>(list);
        set.add("GoLang");
        set.add("GoLang");      //Doesnt store duplicate files
        System.out.println("Set  :" + set);
        set.clear();
        System.out.println("Set after clear() " + set + " (is empty: "+ set.isEmpty() + ")");

        Queue<String> queue = new LinkedList<>();
        queue.offer("Preetham Shetty");
        queue.offer("Anush Shetty");
        queue.offer("Roopesh");
        System.out.println("Queue : " + queue);
        System.out.println("peek() (head) : " + queue.peek());
        System.out.println("Queue : " + queue.poll()); //first in first out [Preetham Shetty leaves queue]
        System.out.println("Queue : " + queue);
        queue.clear();
        System.out.println("Queue isempty : " + queue.isEmpty());




        Map<Integer, String> map = new HashMap<>();
        map.put(1, "Preetham Shetty");
        map.put(2, "Anush Shetty");
        map.put(3, "AppuShetty");
        System.out.println("Maps : " + map);
        System.out.println("Map Item : " + map.get(2));
        System.out.println("ContainKey(3)       : " + map.containsKey(3));

        //keyset(), values(), entryset()
        System.out.println("Keyset()    :" + map.keySet());
        System.out.println("Values()    :" + map.values());
        System.out.println("entryset()    :" + map.entrySet());

        Set<Integer> hs = new HashSet<>(List.of(40,10,30,10));
        Set<Integer> ts = new TreeSet<>(List.of(40,10,30,10));
        System.out.println(hs + " || " + ts);

        
        Map<String, Integer> map1 = new HashMap<>();
        map1.put("Preetham Shetty",1);
        map1.put("Anush Shetty", 3);
        map1.put( "AppuShetty", 2);
        System.out.println("Maps : " + map1);
        System.out.println("Map Item : " + map1.get("Anush Shetty"));
        System.out.println("ContainKey(3)       : " + map1.containsKey("Anush Shetty"));

        Map<String, Integer> sorted = new TreeMap<>(map1);
        System.out.println(sorted);


        String text =   "to be or not to be";                      
        Map<String, Integer> freq = new TreeMap<>();
        for (String w : text.split(" "))
            freq.put(w, freq.getOrDefault(w, 0)+1);
        System.out.println(freq);

        
    }
}