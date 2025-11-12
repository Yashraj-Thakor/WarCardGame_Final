package ca.sheridancollege.project;

public class WarPlayer extends Player {
    private int score;

    public WarPlayer(String name) {
        super(name);
        this.score = 0;
    }

    public void incrementScore() {
        score++;
    }

    public int getScore() {
        return score;
    }
}
