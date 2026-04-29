package no3.model;

public abstract class Game {
    protected String title;
    protected int price;

    public Game(String title, int price) {
        this.title = title;
        this.price = price;
    }

    public abstract void display();

    @Override
    public String toString() {
        return title + " | Harga: " + price;
    }
}