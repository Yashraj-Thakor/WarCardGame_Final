package ca.sheridancollege.project;

public class WarGame extends Game {
    private GroupOfCards deck;

    public WarGame(String name) {
        super(name);
        deck = new GroupOfCards();
        createDeck();
        deck.shuffle();
    }

    private void createDeck() {
        String[] suits = {"Hearts", "Diamonds", "Clubs", "Spades"};
        for (String suit : suits) {
            for (int value = 2; value <= 14; value++) { // 2–14 (Ace = 14)
                deck.addCard(new WarCard(suit, value));
            }
        }
    }

    private void dealCards() {
        int playerIndex = 0;
        while (deck.getSize() > 0) {
            Card card = deck.draw();
            players.get(playerIndex).addCard(card);
            playerIndex = (playerIndex + 1) % players.size();
        }
    }

    @Override
    public void play() {
        System.out.println("Starting game: " + name);
        dealCards();

        while (players.get(0).getHandSize() > 0 && players.get(1).getHandSize() > 0) {
            WarCard card1 = (WarCard) players.get(0).play();
            WarCard card2 = (WarCard) players.get(1).play();

            System.out.println(players.get(0).getName() + " plays " + card1);
            System.out.println(players.get(1).getName() + " plays " + card2);

            int result = card1.compareTo(card2);
            if (result > 0) {
                ((WarPlayer) players.get(0)).incrementScore();
                System.out.println(players.get(0).getName() + " wins the round!\n");
            } else if (result < 0) {
                ((WarPlayer) players.get(1)).incrementScore();
                System.out.println(players.get(1).getName() + " wins the round!\n");
            } else {
                System.out.println("It's a tie!\n");
            }
        }

        declareWinner();
    }

    @Override
    public void declareWinner() {
        WarPlayer p1 = (WarPlayer) players.get(0);
        WarPlayer p2 = (WarPlayer) players.get(1);

        System.out.println("\nFinal Scores:");
        System.out.println(p1.getName() + ": " + p1.getScore());
        System.out.println(p2.getName() + ": " + p2.getScore());

        if (p1.getScore() > p2.getScore()) {
            System.out.println("🏆 " + p1.getName() + " wins the game!");
        } else if (p1.getScore() < p2.getScore()) {
            System.out.println("🏆 " + p2.getName() + " wins the game!");
        } else {
            System.out.println("It's a draw!");
        }
    }
}
