import java.util.*;

public class collectioninterfaceBasics {
    public static void main(String[] args){
        // List<String> list = new ArrayList<>();
        
        // list.add("Java");
        // list.add("Python");
        // list.add("Java");
        // list.add("JavaScript");
        // System.out.println("List : " + list);

        // //get(i), set(i, x), indexOf(x),subList(a, b)
        // System.out.println("get(1)          :" + list.get(1));
        // list.set(2, "Go");
        // System.out.println("After set(2, Go)     :"+ list.set(2,"Go"));
        // System.out.println("Index of (Go)       : "+ list.indexOf("Go"));
        // System.out.println("Sublist (1,3)       : " + list.subList(1, 3));
        

        // //contains(), size(), remove(), isEmpty(), clear()
        // System.out.println("Contains Java       :"+ list.contains("Java"));
        // System.out.println("size()   :"+ list.size());
        // list.remove("Python");
        // System.out.println("After remove        :"  +list);
        // list.clear();
        // System.out.println("IsEmpty     :" + list.isEmpty());


        // Set<String> set = new HashSet<>(list);
        // set.add("GoLang");
        // set.add("GoLang");      //Doesnt store duplicate files
        // System.out.println("Set  :" + set);
        // set.clear();
        // System.out.println("Set after clear() " + set + " (is empty: "+ set.isEmpty() + ")");

        Queue<String> queue = new LinkedList<>();
        queue.offer("Preetham Shetty");
        queue.offer("Anush Shetty");
        queue.offer("Roopesh");
        System.out.println("Queue : " + queue);
        System.out.println("peek() (head) : " + queue.peek());
        System.out.println("Queue : " + queue.poll()); //first in first out [Preetham Shetty leaves queue]
        System.out.println("Queue : " + queue);




        // Map<Integer, String> map = new HashMap<>();
        // map.put(1, "Preetham Shetty");
        // map.put(2, "Anush Shetty");
        // System.out.println("Maps : " + map);
        // System.out.println("Map Item : " + map.get(2));


    }
}