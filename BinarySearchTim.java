import java.util.ArrayList;
import java.util.Collections;

public class BinarySearchTim {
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

        Collections.sort(tinggiB);

        System.out.println("Cari tinggi 168 di Tim B:");
        System.out.println(Collections.frequency(tinggiB, 168));

        System.out.println("Cari tinggi 160 di Tim B:");
        System.out.println(Collections.frequency(tinggiB, 160));

        System.out.println();

        System.out.println("Cari berat 56 di Tim A:");
        System.out.println(Collections.frequency(beratA, 56));

        System.out.println("Cari berat 53 di Tim A:");
        System.out.println(Collections.frequency(beratA, 53));

        boolean samaTinggi =
                !Collections.disjoint(tinggiA, tinggiB);

        boolean samaBerat =
                !Collections.disjoint(beratA, beratB);

        System.out.println();

        System.out.println("Ada tinggi yang sama? " + samaTinggi);
        System.out.println("Ada berat yang sama? " + samaBerat);
    }
}