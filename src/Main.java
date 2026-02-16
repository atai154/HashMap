import java.util.Map;
import java.util.HashMap;//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
import java.util.Scanner;
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        HashMap<String, Integer> score = new HashMap<>();
        score.put("Aiazada", 67);
        score.put("Misha", 98);
        score.put("Kanykei", 85);
        score.put("Kirill", 100);
        System.out.println(score.size());
        for(Map.Entry<String, Integer> entry : score.entrySet()){
            System.out.println(entry.getKey() + ":" + entry.getValue());
        }
    }
}