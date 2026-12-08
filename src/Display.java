
import javax.swing.JFrame;

/**
 * Creates the main application window for the Sudoku game.
 * This class sets up the frame, window settings, and
 * loads the title screen when the application starts.
 *
 * @author Rain Brown
 */

public class Display extends JFrame {
    /**
     * Constructs the main display window and initializes
     * the title screen.
     */

    public Display() {

        setTitle("Sudoku");

        setSize(600, 820);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setLocationRelativeTo(null);

        setResizable(false);

        add(new GameBoard());

        setVisible(true);
    }
}

