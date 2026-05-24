import java.util.ArrayList;
import java.util.Collections;

public class MaxMin {
    public static void main(String[] args) {

        ArrayList<Integer> tinggiA = new ArrayList<Integer>();
        ArrayList<Integer> beratA = new ArrayList<Integer>();

        ArrayList<Integer> tinggiB = new ArrayList<Integer>();
        ArrayList<Integer> beratB = new ArrayList<Integer>();

        Collections.addAll(tinggiA,
                168,170,165,168,172,
                170,169,165,171,166);

        Collections.addAll(beratA,
                50,60,56,55,60,
                70,66,56,72,56);

        Collections.addAll(tinggiB,
                170,167,165,166,168,
                175,172,171,168,169);

        Collections.addAll(beratB,
                66,60,59,58,58,
                71,68,68,65,60);

        System.out.println("Tim A");
        System.out.println("Tinggi Max : " + Collections.max(tinggiA));
        System.out.println("Tinggi Min : " + Collections.min(tinggiA));
        System.out.println("Berat Max : " + Collections.max(beratA));
        System.out.println("Berat Min : " + Collections.min(beratA));

        System.out.println();

        System.out.println("Tim B");
        System.out.println("Tinggi Max : " + Collections.max(tinggiB));
        System.out.println("Tinggi Min : " + Collections.min(tinggiB));
        System.out.println("Berat Max : " + Collections.max(beratB));
        System.out.println("Berat Min : " + Collections.min(beratB));
    }
}