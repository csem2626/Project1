package edu.canisius.csc213.project1;

public record Card (Suit suit, Rank rank) {

    public enum Suit {HEARTS, DIAMONDS, CLUBS, SPADES}

    public enum Rank {TWO, THREE, FOUR, FIVE, SIX, SEVEN, EIGHT, NINE, TEN, JACK, QUEEN, KING, ACE}

    @Override
    public String toString()
    {return rank + " of " + suit;}
}
//yesyes