package no3.model;

public class GamePC extends Game implements Playable {

    public GamePC(String title, int price) {
        super(title, price);
    }

    @Override
    public void display() {
        System.out.println("Game PC: " + title + " | Harga: " + price);
    }

    @Override
    public void play() {
        System.out.println(title + " dimainkan di PC");
    }
}