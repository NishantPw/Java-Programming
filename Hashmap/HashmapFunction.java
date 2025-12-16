import java.util.HashMap;
import java.util.Map;

public class HashmapFunction {
    public static void main(String[] args) {
        HashMap<Integer, String> hashMap = new HashMap<>();
        hashMap.put(1, "Chetan");
        hashMap.put(3, "Sakshi");
        hashMap.put(4, "Nishu");
        hashMap.put(6, "Rutik");
        hashMap.put(7, "Hardik");
        hashMap.put(8, "xyz");
        System.out.println("The value in the table are : " + hashMap);
        String result = hashMap.get(3);
        System.out.println("Value of give key is " + result);
        System.out.println(hashMap.containsKey(2));

        hashMap.remove(8);
        System.out.println("Updated Hashmap " + hashMap);

        for (Map.Entry<Integer, String> e : hashMap.entrySet()) {
            System.out.println("Hashmap is");
            System.out.println(e.getKey() + " " + e.getValue());

        }
    }
}