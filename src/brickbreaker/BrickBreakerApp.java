package brickbreaker;

import javax.swing.JFrame;

/**
 * Entry point for the Brick Breaker game.
 * Creates the game window and starts the game loop.
 * 
 * @author Aniket Chaudhari
 */
public class BrickBreakerApp {

    // Window dimensions
    private static final int WINDOW_WIDTH = 700;
    private static final int WINDOW_HEIGHT = 600;

    public static void main(String[] args) {
        JFrame frame = new JFrame();
        GamePanel gamePanel = new GamePanel();

        frame.setTitle("Brick Breaker");
        frame.setBounds(10, 10, WINDOW_WIDTH, WINDOW_HEIGHT);
        frame.setResizable(false);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);

        // Add the game panel to the window
        frame.add(gamePanel);
        frame.setVisible(true);
    }
}
