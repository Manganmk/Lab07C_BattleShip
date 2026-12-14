import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ShipTest
{
    Ship ship;

    @BeforeEach
    void setUp()
    {
        ship = new Ship(3);
    }

    @Test
    void constructor()
    {
        assertEquals(3, ship.getSize());
        assertEquals(0, ship.getHits());
        assertFalse(ship.isSunk());
    }

    @Test
    void constructorRejectsZeroSize()
    {
        assertThrows(IllegalArgumentException.class, () -> new Ship(0));
    }

    @Test
    void horizontalPosition()
    {
        ship.setPosition(4, 2, true);
        assertEquals(4, ship.getRow(0));
        assertEquals(2, ship.getCol(0));
        assertEquals(4, ship.getRow(2));
        assertEquals(4, ship.getCol(2));
    }

    @Test
    void verticalPosition()
    {
        ship.setPosition(1, 7, false);
        assertEquals(1, ship.getRow(0));
        assertEquals(3, ship.getRow(2));
        assertEquals(7, ship.getCol(2));
    }

    @Test
    void sinksAfterEveryPartIsHit()
    {
        ship.hit();
        ship.hit();
        assertFalse(ship.isSunk());
        ship.hit();
        assertTrue(ship.isSunk());
    }

    @Test
    void extraHitsDoNotGoPastSize()
    {
        for (int i = 0; i < 5; i++)
        {
            ship.hit();
        }
        assertEquals(3, ship.getHits());
    }
}
