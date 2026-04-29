package no2;
import java.util.ArrayList;

public class ContohArrayList {
    public static void main(String[] args) {

        ArrayList<String> nama = new ArrayList<>();

        // tambah data
        nama.add("Aldi");
        nama.add("Ferdi");
        nama.add("Kahla");

        // tampilkan
        System.out.println("Data ArrayList:");
        for (String n : nama) {
            System.out.println(n);
        }

        // hapus 1 data
        nama.remove("Ferdi");

        System.out.println("\nSetelah dihapus:");
        for (String n : nama) {
            System.out.println(n);
        }
    }
}