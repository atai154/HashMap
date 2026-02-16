import java.util.Map;
import java.util.HashMap;//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
import java.util.Scanner;
import java.util.ArrayList;
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class task14 {
    public static void main(String[] args) {
        String[] words = {"hi", "book", "java", "sun", "loop", "map"};
        HashMap<Integer, ArrayList<String>> map = new HashMap<>();
        for (String word : words) {
            map.computeIfAbsent(word.length(), k -> new ArrayList<>()).add(word);
        }
        System.out.println(map);
    }
}