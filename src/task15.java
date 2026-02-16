import java.util.Map;
import java.util.HashMap;//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
import java.util.Scanner;
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class task15 {
    public static void main(String[] args) {
        String text = "swiss";
        HashMap<Character, Integer> freq = new HashMap<>();

        for (char c : text.toCharArray()) {
            freq.put(c, freq.getOrDefault(c, 0) + 1);
        }

        char firstUnique = ' ';
        for (char c : text.toCharArray()) {
            if (freq.get(c) == 1) {
                firstUnique = c;
                break;
            }
        }

        System.out.println(firstUnique == ' ' ? "None" : firstUnique);
    }
}