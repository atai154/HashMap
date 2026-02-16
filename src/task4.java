import java.util.Map;
import java.util.HashMap;//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
import java.util.Scanner;
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class task4 {
    public static void main(String[] args) {
        HashMap<String, Integer> www = new HashMap<>();
        www.put("Azat", 3);
        www.put("Maka", 5);
        www.put("Kate", 1);
        www.remove("Azat");
        System.out.println(www);
        Integer removed = www.remove("Koka");
        if(removed != null){
            System.out.println("succefull");
        } else{
            System.out.println("key not found");
        }

    }
}