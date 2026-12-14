import java.util.ArrayList;
import java.util.Random;

public class BattleshipBoard
{
    public static final int SIZE = 10;
    public static final int[] SHIP_SIZES = {5, 4, 3, 3, 2};

    private Ship[][] grid = new Ship[SIZE][SIZE];
    private boolean[][] fired = new boolean[SIZE][SIZE];
    private ArrayList<Ship> ships = new ArrayList<>();

    public ArrayList<Ship> getShips()
    {
        return ships;
    }

    public boolean hasShipAt(int row, int col)
    {
        return grid[row][col] != null;
    }

    public boolean hasBeenFired(int row, int col)
    {
        return fired[row][col];
    }

    public void placeShipsRandomly(Random random)
    {
        for (int size : SHIP_SIZES)
        {
            Ship ship = new Ship(size);
            placeShipRandomly(ship, random);
        }
    }

    private void placeShipRandomly(Ship ship, Random random)
    {
        boolean placed = false;
        while (!placed)
        {
            boolean horizontal = random.nextBoolean();
            int line = random.nextInt(SIZE);

            ArrayList<Integer> starts = findOpenStarts(line, horizontal, ship.getSize());
            if (!starts.isEmpty())
            {
                int start = starts.get(random.nextInt(starts.size()));
                if (horizontal)
                {
                    placeShip(ship, line, start, true);
                }
                else
                {
                    placeShip(ship, start, line, false);
                }
                placed = true;
            }
        }
    }

    private ArrayList<Integer> findOpenStarts(int line, boolean horizontal, int shipSize)
    {
        ArrayList<Integer> starts = new ArrayList<>();
        int run = 0;
        for (int i = 0; i < SIZE; i++)
        {
            boolean blank = horizontal ? grid[line][i] == null : grid[i][line] == null;
            if (blank)
            {
                run++;
                if (run >= shipSize)
                {
                    starts.add(i - shipSize + 1);
                }
            }
            else
            {
                run = 0;
            }
        }
        return starts;
    }

    public void placeShip(Ship ship, int startRow, int startCol, boolean horizontal)
    {
        ship.setPosition(startRow, startCol, horizontal);
        for (int part = 0; part < ship.getSize(); part++)
        {
            int row = ship.getRow(part);
            int col = ship.getCol(part);
            if (row < 0 || row >= SIZE || col < 0 || col >= SIZE || grid[row][col] != null)
            {
                throw new IllegalArgumentException("Ship does not fit at " + startRow + "," + startCol);
            }
        }
        for (int part = 0; part < ship.getSize(); part++)
        {
            grid[ship.getRow(part)][ship.getCol(part)] = ship;
        }
        ships.add(ship);
    }

    public Ship fireAt(int row, int col)
    {
        fired[row][col] = true;
        Ship ship = grid[row][col];
        if (ship != null)
        {
            ship.hit();
        }
        return ship;
    }

    public boolean allShipsSunk()
    {
        for (Ship ship : ships)
        {
            if (!ship.isSunk())
            {
                return false;
            }
        }
        return !ships.isEmpty();
    }
}
