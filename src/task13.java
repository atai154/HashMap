import java.util.Map;
import java.util.HashMap;//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
import java.util.Scanner;
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class task13 {
    public static void main(String[] args) {
        String str = "Mississippi";
        HashMap<Character, Integer> map2 = new HashMap<>();
        for(int i = 0; i < str.length(); i++){
            char c = str.charAt(i);
            if(Character.isLetter(c)){
                c = Character.toLowerCase(c);
                map2.put(c, map2.getOrDefault(c, 0) + 1);
            }
        }
        System.out.println(map2);

    }
}