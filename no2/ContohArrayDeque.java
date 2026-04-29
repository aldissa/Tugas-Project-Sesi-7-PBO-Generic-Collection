package no2;
import java.util.ArrayDeque;

public class ContohArrayDeque {
    public static void main(String[] args) {

        ArrayDeque<String> antrian = new ArrayDeque<>();

        // tambah data (enqueue)
        antrian.add("Aldi");
        antrian.add("Ferdi");
        antrian.add("Kahla");

        System.out.println("Antrian awal: " + antrian);

        // ambil dari depan (dequeue)
        antrian.poll();

        System.out.println("Setelah 1 orang keluar: " + antrian);

        // tambah lagi
        antrian.add("Doni");

        System.out.println("Antrian sekarang: " + antrian);
    }
}