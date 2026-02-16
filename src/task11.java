import java.util.Map;
import java.util.HashMap;//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
import java.util.Scanner;
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class task11 {
    public static void main(String[] args) {
        HashMap<String, Integer> ppp = new HashMap<>();
        ppp.put("Aida", 77);
        ppp.put("Kola", 81);
        ppp.put("Lola", 56);
        ppp.put("Juja", 87);
        ppp.put("Pasha", 90);
        int max = 0;
        String top = "";
        for(Map.Entry<String, Integer> entry: ppp.entrySet()){
            if(entry.getValue() > max){
                max = entry.getValue();
                top = entry.getKey();
            }
        }
        System.out.println(top + " " + max);
    }
}