import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;

public class BattleshipTile extends JButton
{
    public static final Color WAVE_COLOR = new Color(100, 170, 230);
    public static final Color MISS_COLOR = new Color(230, 190, 0);
    public static final Color HIT_COLOR = new Color(220, 30, 30);

    private int row;
    private int col;

    public BattleshipTile(int row, int col)
    {
        super();
        this.row = row;
        this.col = col;
        setFocusPainted(false);
        showBlank();
    }

    public int getRow()
    {
        return row;
    }

    public int getCol()
    {
        return col;
    }

    public void showBlank()
    {
        setEnabled(true);
        showMark("~", WAVE_COLOR);
    }

    public void showMiss()
    {
        showMark("M", MISS_COLOR);
        setEnabled(false);
    }

    public void showHit()
    {
        showMark("X", HIT_COLOR);
        setEnabled(false);
    }

    private void showMark(String mark, Color color)
    {
        BufferedImage image = new BufferedImage(36, 36, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g = image.createGraphics();
        g.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
        g.setFont(new Font("SansSerif", Font.BOLD, 28));
        g.setColor(color);
        FontMetrics metrics = g.getFontMetrics();
        int x = (36 - metrics.stringWidth(mark)) / 2;
        int y = (36 - metrics.getHeight()) / 2 + metrics.getAscent();
        g.drawString(mark, x, y);
        g.dispose();

        ImageIcon icon = new ImageIcon(image);
        setIcon(icon);
        setDisabledIcon(icon);
    }
}
