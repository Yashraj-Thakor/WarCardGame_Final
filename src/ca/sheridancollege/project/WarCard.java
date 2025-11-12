package ca.sheridancollege.project;

public class WarCard extends Card implements Comparable<WarCard> {

    public WarCard(String suit, int value) {
        super(suit, value);
    }

    @Override
    public String toString() {
        String[] values = {"", "", "2", "3", "4", "5", "6", "7",
                           "8", "9", "10", "Jack", "Queen", "King", "Ace"};
        return values[getValue()] + " of " + getSuit();
    }

    @Override
    public int compareTo(WarCard other) {
        return Integer.compare(this.getValue(), other.getValue());
    }
}
