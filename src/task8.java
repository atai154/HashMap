import java.util.Map;
import java.util.HashMap;//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
import java.util.Scanner;
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class task8 {
    public static void main(String[] args) {
        HashMap<String, Integer> ttt = new HashMap<>();
        ttt.put("Aida", 85);
        boolean replace = ttt.replace("Aida", 85, 86);
        ttt.replace("Aida,=", 91);
        ttt.replace("Kotok", 80);
        System.out.println(ttt);
    }
}