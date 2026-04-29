package no3.model;

public class GameMobile extends Game implements Playable {

    public GameMobile(String title, int price) {
        super(title, price);
    }

    @Override
    public void display() {
        System.out.println("Game Mobile: " + title + " | Harga: " + price);
    }

    @Override
    public void play() {
        System.out.println(title + " dimainkan di HP");
    }
}
