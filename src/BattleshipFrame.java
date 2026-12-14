import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class BattleshipFrame extends JFrame
{
    private BattleshipGame game = new BattleshipGame();
    private BattleshipTile[][] tiles = new BattleshipTile[BattleshipBoard.SIZE][BattleshipBoard.SIZE];

    private JPanel mainPanel;
    private JPanel boardPanel;
    private JPanel statusPanel;
    private JPanel buttonPanel;

    private JLabel titleLabel;
    private JTextField missField;
    private JTextField strikeField;
    private JTextField totalMissField;
    private JTextField totalHitField;

    private JButton playAgainButton;
    private JButton quitButton;

    private Font titleFont = new Font("SansSerif", Font.BOLD, 36);
    private Font statusFont = new Font("SansSerif", Font.BOLD, 18);
    private Font buttonFont = new Font("SansSerif", Font.BOLD, 18);

    public BattleshipFrame()
    {
        mainPanel = new JPanel(new BorderLayout(15, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));

        titleLabel = new JLabel("BATTLESHIP", JLabel.CENTER);
        titleLabel.setFont(titleFont);
        titleLabel.setForeground(new Color(20, 60, 120));
        mainPanel.add(titleLabel, BorderLayout.NORTH);

        createBoardPanel();
        mainPanel.add(boardPanel, BorderLayout.CENTER);

        createStatusPanel();
        mainPanel.add(statusPanel, BorderLayout.EAST);

        createButtonPanel();
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        add(mainPanel);

        setSize(1000, 750);
        setLocationRelativeTo(null);
    }

    private void createBoardPanel()
    {
        boardPanel = new JPanel(new GridLayout(BattleshipBoard.SIZE, BattleshipBoard.SIZE, 2, 2));
        boardPanel.setBorder(BorderFactory.createTitledBorder("Click a cell to fire"));

        ActionListener tileListener = e ->
        {
            BattleshipTile clicked = (BattleshipTile) e.getSource();
            fireAt(clicked);
        };

        for (int row = 0; row < BattleshipBoard.SIZE; row++)
        {
            for (int col = 0; col < BattleshipBoard.SIZE; col++)
            {
                tiles[row][col] = new BattleshipTile(row, col);
                tiles[row][col].addActionListener(tileListener);
                boardPanel.add(tiles[row][col]);
            }
        }
    }

    private void createStatusPanel()
    {
        statusPanel = new JPanel(new GridLayout(8, 1, 0, 4));
        statusPanel.setBorder(BorderFactory.createTitledBorder("Status"));
        statusPanel.setPreferredSize(new Dimension(220, 0));

        missField = addStatus("Misses in a row [0-5]");
        strikeField = addStatus("Strikes [0-3]");
        totalMissField = addStatus("Total Misses [0-83]");
        totalHitField = addStatus("Total Hits [0-17]");
    }

    private JTextField addStatus(String labelText)
    {
        JLabel label = new JLabel(labelText);
        label.setFont(new Font("SansSerif", Font.PLAIN, 14));
        JTextField field = new JTextField("0");
        field.setFont(statusFont);
        field.setHorizontalAlignment(JTextField.CENTER);
        field.setEditable(false);
        statusPanel.add(label);
        statusPanel.add(field);
        return field;
    }

    private void createButtonPanel()
    {
        buttonPanel = new JPanel(new GridLayout(1, 2, 40, 0));
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(5, 200, 5, 200));

        playAgainButton = new JButton("Play Again");
        quitButton = new JButton("Quit");

        playAgainButton.setFont(buttonFont);
        quitButton.setFont(buttonFont);

        playAgainButton.addActionListener(e -> confirmPlayAgain());
        quitButton.addActionListener(e -> confirmQuit());

        buttonPanel.add(playAgainButton);
        buttonPanel.add(quitButton);
    }

    private void fireAt(BattleshipTile tile)
    {
        BattleshipGame.ShotResult result = game.fire(tile.getRow(), tile.getCol());

        switch (result)
        {
            case ALREADY_FIRED:
                return;
            case MISS:
            case LOSS:
                tile.showMiss();
                break;
            default:
                tile.showHit();
                break;
        }
        updateStatus();

        if (result == BattleshipGame.ShotResult.SUNK)
        {
            JOptionPane.showMessageDialog(this, "You sunk a ship!", "Sunk!",
                    JOptionPane.INFORMATION_MESSAGE);
        }
        else if (result == BattleshipGame.ShotResult.WIN)
        {
            JOptionPane.showMessageDialog(this, "You sunk the final ship. You win!", "You Win!",
                    JOptionPane.INFORMATION_MESSAGE);
            askToPlayAgain();
        }
        else if (result == BattleshipGame.ShotResult.LOSS)
        {
            revealShips();
            JOptionPane.showMessageDialog(this, "That's 3 strikes. You lose!", "You Lose",
                    JOptionPane.INFORMATION_MESSAGE);
            askToPlayAgain();
        }
    }

    private void revealShips()
    {
        for (int row = 0; row < BattleshipBoard.SIZE; row++)
        {
            for (int col = 0; col < BattleshipBoard.SIZE; col++)
            {
                if (game.getBoard().hasShipAt(row, col) && !game.getBoard().hasBeenFired(row, col))
                {
                    tiles[row][col].setBackground(Color.LIGHT_GRAY);
                }
            }
        }
    }

    private void updateStatus()
    {
        missField.setText(String.valueOf(game.getMissCount()));
        strikeField.setText(String.valueOf(game.getStrikeCount()));
        totalMissField.setText(String.valueOf(game.getTotalMisses()));
        totalHitField.setText(String.valueOf(game.getTotalHits()));
    }

    private void askToPlayAgain()
    {
        int answer = JOptionPane.showConfirmDialog(this, "Do you want to play again?", "Play Again?",
                JOptionPane.YES_NO_OPTION);
        if (answer == JOptionPane.YES_OPTION)
        {
            startNewGame();
        }
        else
        {
            System.exit(0);
        }
    }

    private void confirmPlayAgain()
    {
        int answer = JOptionPane.showConfirmDialog(this,
                "Are you sure you want to start a new game?", "Play Again",
                JOptionPane.YES_NO_OPTION);
        if (answer == JOptionPane.YES_OPTION)
        {
            startNewGame();
        }
    }

    private void confirmQuit()
    {
        int answer = JOptionPane.showConfirmDialog(this, "Are you sure you want to quit?", "Quit",
                JOptionPane.YES_NO_OPTION);
        if (answer == JOptionPane.YES_OPTION)
        {
            System.exit(0);
        }
    }

    private void startNewGame()
    {
        game.newGame();
        for (int row = 0; row < BattleshipBoard.SIZE; row++)
        {
            for (int col = 0; col < BattleshipBoard.SIZE; col++)
            {
                tiles[row][col].setBackground(null);
                tiles[row][col].showBlank();
            }
        }
        updateStatus();
    }
}
