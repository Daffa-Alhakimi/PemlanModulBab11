import java.util.ArrayList;
import java.util.Collections;

public class TinggiBadan {
    public static void main(String[] args) {

        ArrayList<Integer> timA = new ArrayList<Integer>();
        ArrayList<Integer> timB = new ArrayList<Integer>();

        Collections.addAll(timA,
                168,170,165,168,172,
                170,169,165,171,166);

        Collections.addAll(timB,
                170,167,165,166,168,
                175,172,171,168,169);

        System.out.println("Tinggi Tim A:");
        System.out.println(timA);

        Collections.sort(timA);
        System.out.println("Ascending:");
        System.out.println(timA);

        Collections.sort(timA, Collections.reverseOrder());
        System.out.println("Descending:");
        System.out.println(timA);

        System.out.println();

        System.out.println("Tinggi Tim B:");
        System.out.println(timB);

        Collections.sort(timB);
        System.out.println("Ascending:");
        System.out.println(timB);

        Collections.sort(timB, Collections.reverseOrder());
        System.out.println("Descending:");
        System.out.println(timB);
    }
}