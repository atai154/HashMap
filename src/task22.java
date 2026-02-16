import java.util.HashMap;//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
import java.util.Scanner;
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class task22 {
    public static void main(String[] args) {
        String text = "java java python python python c c c c c";
        String[] words = text.split(" ");
        HashMap<String, Integer> freq = new HashMap<>();
        for (String word : words) {
            freq.put(word, freq.getOrDefault(word, 0) + 1);
        }
        String top1 = "";
        String top2 = "";
        int max1 = 0;
        int max2 = 0;
        for (var entry : freq.entrySet()) {
            int val = entry.getValue();
            if (val > max1) {
                max2 = max1;
                top2 = top1;
                max1 = val;
                top1 = entry.getKey();
            } else if (val > max2) {
                max2 = val;
                top2 = entry.getKey();
            }
        }

        System.out.println("Top 2: " + top1 + " (" + max1 + "), " + top2 + " (" + max2 + ")");
    }
}
