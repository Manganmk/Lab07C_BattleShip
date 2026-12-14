import javax.swing.*;

public class BattleshipRunner
{
    public static void main(String[] args)
    {
        JFrame frame = new BattleshipFrame();
        frame.setTitle("Battleship");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}
