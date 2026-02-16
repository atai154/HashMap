import java.util.Map;
import java.util.HashMap;//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
import java.util.Scanner;
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class tasks6 {
    public static void main(String[] args) {
        HashMap<String, Integer> eee = new HashMap<>();
        eee.put("Mira", 2);
        eee.put("Aida", 1);
        eee.put("Azat", 3);
        Integer def = eee.getOrDefault("Mira", -1);
        if(def == -1){
            System.out.println("not found");
        } else{
            System.out.println("Found " + def);
            Integer def1 = eee.getOrDefault("Kika", -1);
            if(def1 == -1){
                System.out.println("Not found");
            }else{
                System.out.println("Found " + def1);
            }
        }
    }
}