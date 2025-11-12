package ca.sheridancollege.project;

public class Main {
    public static void main(String[] args) {
        WarGame warGame = new WarGame("War Card Battle");

        WarPlayer player1 = new WarPlayer("Alice");
        WarPlayer player2 = new WarPlayer("Bob");

        warGame.addPlayer(player1);
        warGame.addPlayer(player2);

        warGame.play();
    }
}
