package no3.model;
import java.util.ArrayList;

public class GameStore<T> {
    private ArrayList<T> games = new ArrayList<>();

    public void addGame(T game) {
        games.add(game);
    }

    public void showGames() {
        for (T g : games) {
            System.out.println(g);
        }
    }
}