import java.awt.Color;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import javax.swing.JPanel;


/**
 * Creates the title screen for the Sudoku game.
 * Displays a purple background, a title bar,
 * the game title, and a Play button.
 *
 * @author Rain Brown
 */

public class TitleScreen extends JPanel {

    /**
     * Paints all the visual elements of the title screen.
     * Draws the background, title bar, Play button,
     * and centers the text within their respective areas.
     *
     * @param g the Graphics object used to draw components
     */

    @Override
    protected void paintComponent(Graphics g) {

        super.paintComponent(g);

        Graphics2D g2 = (Graphics2D) g;

        g2.setRenderingHint(
                RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON
        );

        // Background Color (change back to regular when i get the chance)
        g2.setColor(new Color(193, 123, 192));
        g2.fillRect(0, 0, getWidth(), getHeight());

        // Title
        Color myPurple = new Color(159, 123, 193);

        g2.setColor(myPurple);
        g2.fillRoundRect(20, 150, getWidth() - 40, 150, 20, 20);

        g2.setColor(Color.BLACK);
        g2.drawRoundRect(20, 150, getWidth() - 40, 150, 20, 20);

        // Play button
        Color playButton = new Color(159, 123, 193);

        int buttonWidth = 300;
        int buttonHeight = 70;
        int buttonX = (getWidth() - buttonWidth) / 2;
        int buttonY = 400;

        g2.setColor(playButton);
        g2.fillRoundRect(buttonX, buttonY,
                buttonWidth, buttonHeight,
                20, 20);

        // black border around text
        g2.setColor(Color.BLACK);
        g2.drawRoundRect(buttonX, buttonY,
                buttonWidth, buttonHeight,
                20, 20);
        String playText = "Play";

        g2.setColor(Color.BLACK);
        g2.setFont(new Font("Century Gothic", Font.PLAIN, 30));

        FontMetrics playFM = g2.getFontMetrics();

        int playX = buttonX +
                (buttonWidth - playFM.stringWidth(playText)) / 2;

        int playY = buttonY +
                ((buttonHeight - playFM.getHeight()) / 2)
                + playFM.getAscent();

        g2.drawString(playText, playX, playY);
        String title = "SuDoKu";
        g2.setColor(Color.BLACK);
        g2.setFont(new Font("Century Gothic", Font.PLAIN, 60));FontMetrics titleFM = g2.getFontMetrics();

        int titleX =
                (getWidth() - titleFM.stringWidth(title)) / 2;
        int titleY = 250;
        g2.drawString(title, titleX, titleY);
    }
}
