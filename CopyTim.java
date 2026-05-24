import java.util.ArrayList;
import java.util.Collections;

public class CopyTim {
    public static void main(String[] args) {

        ArrayList<Integer> timB = new ArrayList<Integer>();

        Collections.addAll(timB,
                170,167,165,166,168,
                175,172,171,168,169);

        ArrayList<Integer> timC = new ArrayList<Integer>();

        timC.addAll(timB);

        System.out.println("Tim B:");
        System.out.println(timB);

        System.out.println("Tim C:");
        System.out.println(timC);
    }
}