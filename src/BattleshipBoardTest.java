import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Random;

import static org.junit.jupiter.api.Assertions.*;

class BattleshipBoardTest
{
    BattleshipBoard board;

    @BeforeEach
    void setUp()
    {
        board = new BattleshipBoard();
    }

    @Test
    void newBoardIsEmpty()
    {
        for (int row = 0; row < BattleshipBoard.SIZE; row++)
        {
            for (int col = 0; col < BattleshipBoard.SIZE; col++)
            {
                assertFalse(board.hasShipAt(row, col));
                assertFalse(board.hasBeenFired(row, col));
            }
        }
        assertFalse(board.allShipsSunk());
    }

    @Test
    void placeShipHorizontally()
    {
        board.placeShip(new Ship(4), 2, 3, true);
        assertTrue(board.hasShipAt(2, 3));
        assertTrue(board.hasShipAt(2, 6));
        assertFalse(board.hasShipAt(2, 7));
        assertFalse(board.hasShipAt(3, 3));
    }

    @Test
    void placeShipVertically()
    {
        board.placeShip(new Ship(2), 8, 0, false);
        assertTrue(board.hasShipAt(8, 0));
        assertTrue(board.hasShipAt(9, 0));
    }

    @Test
    void shipCannotHangOffTheBoard()
    {
        assertThrows(IllegalArgumentException.class, () -> board.placeShip(new Ship(5), 0, 7, true));
    }

    @Test
    void shipsCannotOverlap()
    {
        board.placeShip(new Ship(3), 5, 5, true);
        assertThrows(IllegalArgumentException.class, () -> board.placeShip(new Ship(3), 4, 6, false));
    }

    @Test
    void shipsCanTouch()
    {
        board.placeShip(new Ship(3), 5, 2, true);
        board.placeShip(new Ship(3), 5, 5, true);
        assertEquals(2, board.getShips().size());
    }

    @Test
    void randomPlacementAlwaysMakesAValidBoard()
    {
        Random random = new Random(42);
        for (int trial = 0; trial < 2000; trial++)
        {
            BattleshipBoard b = new BattleshipBoard();
            b.placeShipsRandomly(random);

            assertEquals(5, b.getShips().size());

            int shipCells = 0;
            for (int row = 0; row < BattleshipBoard.SIZE; row++)
            {
                for (int col = 0; col < BattleshipBoard.SIZE; col++)
                {
                    if (b.hasShipAt(row, col))
                    {
                        shipCells++;
                    }
                }
            }
            assertEquals(17, shipCells);

            for (Ship ship : b.getShips())
            {
                boolean horizontal = ship.getSize() == 1 || ship.getRow(0) == ship.getRow(1);
                for (int part = 1; part < ship.getSize(); part++)
                {
                    if (horizontal)
                    {
                        assertEquals(ship.getRow(0), ship.getRow(part));
                        assertEquals(ship.getCol(0) + part, ship.getCol(part));
                    }
                    else
                    {
                        assertEquals(ship.getCol(0), ship.getCol(part));
                        assertEquals(ship.getRow(0) + part, ship.getRow(part));
                    }
                }
            }
        }
    }

    @Test
    void fireAtMiss()
    {
        board.placeShip(new Ship(2), 0, 0, true);
        assertNull(board.fireAt(5, 5));
        assertTrue(board.hasBeenFired(5, 5));
    }

    @Test
    void fireAtHit()
    {
        Ship ship = new Ship(2);
        board.placeShip(ship, 0, 0, true);
        assertSame(ship, board.fireAt(0, 1));
        assertEquals(1, ship.getHits());
    }

    @Test
    void allShipsSunk()
    {
        board.placeShip(new Ship(2), 0, 0, true);
        board.placeShip(new Ship(3), 5, 5, false);
        board.fireAt(0, 0);
        board.fireAt(0, 1);
        assertFalse(board.allShipsSunk());
        board.fireAt(5, 5);
        board.fireAt(6, 5);
        board.fireAt(7, 5);
        assertTrue(board.allShipsSunk());
    }
}
