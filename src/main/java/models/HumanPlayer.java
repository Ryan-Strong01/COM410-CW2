package models;

public class HumanPlayer extends Player
{
    public HumanPlayer(String name, CardNumber target, int matchesRequired)
    {
        this(name, target, matchesRequired, 1);
    }

    public HumanPlayer(String name, CardNumber target, int matchesRequired, int guess) {
        super(name, target, matchesRequired, guess);
    }
}
