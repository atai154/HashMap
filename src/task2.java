import java.util.Map;
import java.util.HashMap;//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
import java.util.Scanner;
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class task2 {
    public static void main(String[] args) {
        HashMap<String, Integer> ddd = new HashMap<>();
        ddd.put("Aida", 5);
        ddd.put("Mira", 2);
        if(ddd.containsKey("Mira")){
            System.out.println("found");
        } else{
            System.out.println("not found");
        }
        System.out.println(ddd.get("Aida"));
        System.out.println(ddd.get("Mira"));
    }
}