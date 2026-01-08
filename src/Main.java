import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class Main {

    public static void main(String[] args) {

        Set<String> insieme1 = creaHashSet();

        String elementoDaCercare = "3";

        boolean presente = insieme1.contains(elementoDaCercare);

        System.out.println("L'elemento " + elementoDaCercare + " è presente nel Set? " + presente);
    }

    public static Set<String> creaHashSet() {
        return new HashSet<>(Arrays.asList("1", "2", "3", "4"));
    }
}