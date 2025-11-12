package ca.sheridancollege.project;

import java.util.ArrayList;

public abstract class Game {
    protected String name;
    protected ArrayList<Player> players;

    public Game(String name) {
        this.name = name;
        this.players = new ArrayList<>();
    }

    public void addPlayer(Player p) {
        players.add(p);
    }

    public abstract void play();
    public abstract void declareWinner();
}
