import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BattleshipTileTest
{
    @Test
    void remembersRowAndCol()
    {
        BattleshipTile tile = new BattleshipTile(3, 7);
        assertEquals(3, tile.getRow());
        assertEquals(7, tile.getCol());
    }

    @Test
    void startsBlankAndClickable()
    {
        BattleshipTile tile = new BattleshipTile(0, 0);
        assertTrue(tile.isEnabled());
        assertNotNull(tile.getIcon());
    }

    @Test
    void hitDisablesTile()
    {
        BattleshipTile tile = new BattleshipTile(0, 0);
        tile.showHit();
        assertFalse(tile.isEnabled());
    }

    @Test
    void missDisablesTile()
    {
        BattleshipTile tile = new BattleshipTile(0, 0);
        tile.showMiss();
        assertFalse(tile.isEnabled());
    }

    @Test
    void blankReenablesTile()
    {
        BattleshipTile tile = new BattleshipTile(0, 0);
        tile.showMiss();
        tile.showBlank();
        assertTrue(tile.isEnabled());
    }
}
