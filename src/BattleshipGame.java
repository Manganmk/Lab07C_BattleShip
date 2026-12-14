import java.util.Random;

public class BattleshipGame
{
    public enum ShotResult { ALREADY_FIRED, MISS, HIT, SUNK, WIN, LOSS }

    public static final int MISSES_PER_STRIKE = 5;
    public static final int STRIKES_TO_LOSE = 3;

    private Random random;
    private BattleshipBoard board;
    private int missCount;
    private int strikeCount;
    private int totalMisses;
    private int totalHits;

    public BattleshipGame()
    {
        this(new Random());
    }

    public BattleshipGame(Random random)
    {
        this.random = random;
        newGame();
    }

    public void newGame()
    {
        board = new BattleshipBoard();
        board.placeShipsRandomly(random);
        missCount = 0;
        strikeCount = 0;
        totalMisses = 0;
        totalHits = 0;
    }

    public BattleshipBoard getBoard()
    {
        return board;
    }

    public int getMissCount()
    {
        return missCount;
    }

    public int getStrikeCount()
    {
        return strikeCount;
    }

    public int getTotalMisses()
    {
        return totalMisses;
    }

    public int getTotalHits()
    {
        return totalHits;
    }

    public ShotResult fire(int row, int col)
    {
        if (board.hasBeenFired(row, col))
        {
            return ShotResult.ALREADY_FIRED;
        }

        Ship ship = board.fireAt(row, col);

        if (ship != null)
        {
            totalHits++;
            missCount = 0;
            if (board.allShipsSunk())
            {
                return ShotResult.WIN;
            }
            if (ship.isSunk())
            {
                return ShotResult.SUNK;
            }
            return ShotResult.HIT;
        }

        missCount++;
        totalMisses++;
        if (missCount == MISSES_PER_STRIKE)
        {
            strikeCount++;
            missCount = 0;
        }
        if (strikeCount == STRIKES_TO_LOSE)
        {
            return ShotResult.LOSS;
        }
        return ShotResult.MISS;
    }
}
