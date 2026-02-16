import java.util.Map;
import java.util.HashMap;//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
import java.util.Scanner;
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class task9 {
    public static void main(String[] args) {
        HashMap<String, Integer> yyy = new HashMap<>();
        yyy.put("Aida", 1);
        yyy.put("Mira", 2);
        yyy.put("Zakir", 3);
        yyy.put("Kotok", 4);
        System.out.println(yyy.keySet());
        for(String key:yyy.keySet()){
            System.out.println(key + ":" + yyy.get(key));

        }
        for(int val:yyy.values()){
            System.out.println(val);
        }
        for(Map.Entry<String, Integer> entry:yyy.entrySet()){
            System.out.println(entry.getKey() + ":" + entry.getValue());
        }
    }
}