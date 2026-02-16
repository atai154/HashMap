import java.util.Map;
import java.util.HashMap;//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
import java.util.Scanner;
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class task12 {
    public static void main(String[] args) {
        String sent = "Java is fun and Java is powerful and fun";
        String[] words = sent.toLowerCase().split(" ");
        HashMap<String, Integer> map1 = new HashMap<>();
        for(String word:words){
            map1.put(word, map1.getOrDefault(word, 0) + 1);

        }System.out.println(map1);

    }
}