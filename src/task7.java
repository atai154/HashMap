import java.util.Map;
import java.util.HashMap;//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
import java.util.Scanner;
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class task7 {
    public static void main(String[] args) {
        HashMap<String, Integer> qqq = new HashMap<>();
        qqq.put("Aida", 79);
        qqq.put("Lola", 55);
        qqq.putIfAbsent("Aida", 90);
        qqq.putIfAbsent("Mira", 88);
        System.out.println(qqq);
    }
}