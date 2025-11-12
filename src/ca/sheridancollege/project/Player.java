package ca.sheridancollege.project;

public class Player {
    private String name;
    private GroupOfCards hand = new GroupOfCards();

    public Player(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public GroupOfCards getHand() {
        return hand;
    }

    public void addCard(Card card) {
        hand.addCard(card);
    }

    public Card play() {
        return hand.draw();
    }

    public int getHandSize() {
        return hand.getSize();
    }
}
