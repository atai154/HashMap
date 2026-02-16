import java.util.Map;
import java.util.HashMap;//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
import java.util.Scanner;
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class task5 {
    public static void main(String[] args) {
        HashMap<String, Integer> fff = new HashMap<>();
        fff.put("Klara", 3);
        fff.put("Misha", 1);
        fff.put("Oleg", 5);
        fff.put("Kirill", 4);
        fff.clear();
        System.out.println(fff.isEmpty());
        fff.put("Yoka", 9);
        fff.put("Uluk", 8);
    }
}