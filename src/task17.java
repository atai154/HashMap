import java.util.Map;
import java.util.HashMap;//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
import java.util.Scanner;
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class task17 {
    public static void main(String[] args) {
        String[] items = {"apple", "banana", "apple","orange", "banana", "kiwi"};
        HashMap<String, Integer> freq = new HashMap<>();
        for (String item : items) {
            freq.put(item, freq.getOrDefault(item, 0) + 1);
        }
        System.out.println("Уникальные: ");
        for (var entry : freq.entrySet()) {
            if (entry.getValue() == 1) System.out.println(entry.getKey());
        }
        System.out.println("Дублируются: ");
        for (var entry : freq.entrySet()) {
            if (entry.getValue() > 1) System.out.println(entry.getKey() + " -> " + entry.getValue());
        }
    }}