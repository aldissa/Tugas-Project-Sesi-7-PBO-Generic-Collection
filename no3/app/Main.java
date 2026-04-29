package no3.app;
import java.util.Scanner;
import no3.model.*;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        GameStore<Game> store = new GameStore<>();

        int pilih;

        do {
            System.out.println("\n=== GAME STORE ===");
            System.out.println("1. Tambah Game PC");
            System.out.println("2. Tambah Game Mobile");
            System.out.println("3. Lihat Game");
            System.out.println("4. Keluar");
            System.out.print("Pilih: ");
            pilih = input.nextInt();
            input.nextLine();

            switch (pilih) {
                case 1:
                    System.out.print("Judul: ");
                    String titlePC = input.nextLine();
                    System.out.print("Harga: ");
                    int pricePC = input.nextInt();
                    input.nextLine();

                    Game pc = new GamePC(titlePC, pricePC);
                    store.addGame(pc);
                    break;

                case 2:
                    System.out.print("Judul: ");
                    String titleMobile = input.nextLine();
                    System.out.print("Harga: ");
                    int priceMobile = input.nextInt();
                    input.nextLine();

                    Game mobile = new GameMobile(titleMobile, priceMobile);
                    store.addGame(mobile);
                    break;

                case 3:
                    System.out.println("\n=== LIST GAME ===");
                    store.showGames();
                    break;
            }

        } while (pilih != 4);

        input.close();
    }
}