import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Random;

import static org.junit.jupiter.api.Assertions.*;

class BattleshipGameTest
{
    BattleshipGame game;

    @BeforeEach
    void setUp()
    {
        game = new BattleshipGame(new Random(7));
    }

    private int[] findCell(boolean wantShip)
    {
        for (int row = 0; row < BattleshipBoard.SIZE; row++)
        {
            for (int col = 0; col < BattleshipBoard.SIZE; col++)
            {
                if (game.getBoard().hasShipAt(row, col) == wantShip && !game.getBoard().hasBeenFired(row, col))
                {
                    return new int[]{row, col};
                }
            }
        }
        return null;
    }

    private BattleshipGame.ShotResult missOnce()
    {
        int[] cell = findCell(false);
        return game.fire(cell[0], cell[1]);
    }

    @Test
    void newGameStartsAtZero()
    {
        assertEquals(0, game.getMissCount());
        assertEquals(0, game.getStrikeCount());
        assertEquals(0, game.getTotalMisses());
        assertEquals(0, game.getTotalHits());
        assertEquals(5, game.getBoard().getShips().size());
    }

    @Test
    void missCountsGoUp()
    {
        assertEquals(BattleshipGame.ShotResult.MISS, missOnce());
        assertEquals(1, game.getMissCount());
        assertEquals(1, game.getTotalMisses());
    }

    @Test
    void fiveMissesInARowIsAStrike()
    {
        for (int i = 0; i < 5; i++)
        {
            missOnce();
        }
        assertEquals(1, game.getStrikeCount());
        assertEquals(0, game.getMissCount());
        assertEquals(5, game.getTotalMisses());
    }

    @Test
    void threeStrikesLoses()
    {
        BattleshipGame.ShotResult result = null;
        for (int i = 0; i < 15; i++)
        {
            result = missOnce();
        }
        assertEquals(BattleshipGame.ShotResult.LOSS, result);
        assertEquals(3, game.getStrikeCount());
    }

    @Test
    void hitResetsMissCount()
    {
        missOnce();
        missOnce();
        int[] cell = findCell(true);
        BattleshipGame.ShotResult result = game.fire(cell[0], cell[1]);
        assertNotEquals(BattleshipGame.ShotResult.MISS, result);
        assertEquals(0, game.getMissCount());
        assertEquals(2, game.getTotalMisses());
        assertEquals(1, game.getTotalHits());
    }

    @Test
    void firingTheSameCellTwiceDoesNotCount()
    {
        int[] cell = findCell(false);
        game.fire(cell[0], cell[1]);
        assertEquals(BattleshipGame.ShotResult.ALREADY_FIRED, game.fire(cell[0], cell[1]));
        assertEquals(1, game.getTotalMisses());
    }

    @Test
    void sinkingAShipReportsSunk()
    {
        Ship ship = game.getBoard().getShips().get(4);
        BattleshipGame.ShotResult result = null;
        for (int part = 0; part < ship.getSize(); part++)
        {
            result = game.fire(ship.getRow(part), ship.getCol(part));
        }
        assertEquals(BattleshipGame.ShotResult.SUNK, result);
        assertTrue(ship.isSunk());
    }

    @Test
    void sinkingEveryShipWins()
    {
        BattleshipGame.ShotResult result = null;
        int[] cell;
        while ((cell = findCell(true)) != null)
        {
            result = game.fire(cell[0], cell[1]);
        }
        assertEquals(BattleshipGame.ShotResult.WIN, result);
        assertEquals(17, game.getTotalHits());
    }

    @Test
    void newGameResetsCounters()
    {
        missOnce();
        missOnce();
        game.newGame();
        assertEquals(0, game.getMissCount());
        assertEquals(0, game.getTotalMisses());
        assertFalse(game.getBoard().hasBeenFired(0, 0));
    }
}
