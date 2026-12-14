public class Ship
{
    private int size;
    private int[] rows;
    private int[] cols;
    private int hits = 0;

    public Ship(int size)
    {
        if (size < 1)
        {
            throw new IllegalArgumentException("Ship size must be at least 1: " + size);
        }
        this.size = size;
        rows = new int[size];
        cols = new int[size];
    }

    public int getSize()
    {
        return size;
    }

    public int getHits()
    {
        return hits;
    }

    public void setPosition(int startRow, int startCol, boolean horizontal)
    {
        for (int i = 0; i < size; i++)
        {
            rows[i] = horizontal ? startRow : startRow + i;
            cols[i] = horizontal ? startCol + i : startCol;
        }
    }

    public int getRow(int part)
    {
        return rows[part];
    }

    public int getCol(int part)
    {
        return cols[part];
    }

    public void hit()
    {
        if (hits < size)
        {
            hits++;
        }
    }

    public boolean isSunk()
    {
        return hits == size;
    }
}
