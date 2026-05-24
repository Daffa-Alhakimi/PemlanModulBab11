import java.util.ArrayList;
import java.util.Collections;

public class BeratBadan {
    public static void main(String[] args) {

        ArrayList<Integer> timA = new ArrayList<Integer>();
        ArrayList<Integer> timB = new ArrayList<Integer>();

        Collections.addAll(timA,
                50,60,56,55,60,
                70,66,56,72,56);

        Collections.addAll(timB,
                66,60,59,58,58,
                71,68,68,65,60);

        Collections.sort(timA);
        System.out.println("Berat Tim A Ascending:");
        System.out.println(timA);

        Collections.sort(timA, Collections.reverseOrder());
        System.out.println("Berat Tim A Descending:");
        System.out.println(timA);

        System.out.println();

        Collections.sort(timB);
        System.out.println("Berat Tim B Ascending:");
        System.out.println(timB);

        Collections.sort(timB, Collections.reverseOrder());
        System.out.println("Berat Tim B Descending:");
        System.out.println(timB);
    }
}