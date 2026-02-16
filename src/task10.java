import java.util.Map;
import java.util.HashMap;//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
import java.util.Scanner;
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class task10 {
    public static void main(String[] args) {
        HashMap<String, Integer> ooo = new HashMap<>();
        ooo.put("Aida", 77);
        ooo.put("Kola", 81);
        ooo.put("Lola", 56);
        ooo.put("Juja", 87);
        ooo.put("Pasha", 90);
        int count = 0;
        for(Integer score:ooo.values()){
            if(score >= 80){
                count++;
            }
        }
        System.out.println(count);
    }
}