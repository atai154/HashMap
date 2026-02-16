import java.util.Map;
import java.util.HashMap;//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
import java.util.Scanner;
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class task3 {
    public static void main(String[] args) {
        HashMap<String, Integer> kkk = new HashMap<>();
        kkk.put("Dana", 89);
        System.out.println("Initial map: " + kkk);
        Integer oldValue = kkk.put("Dana", 80);
        System.out.println("Old value of Dana: " + oldValue);
        System.out.println("Updated map: " + kkk);
    }
}