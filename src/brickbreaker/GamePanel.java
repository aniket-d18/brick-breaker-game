package brickbreaker;

import javax.swing.JPanel;
import javax.swing.Timer;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.RenderingHints;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

/**
 * Core game panel that handles rendering, physics, and input.
 * Manages the ball, paddle, bricks, scoring, and game state.
 * 
 * @author Aniket Chaudhari
 */
public class GamePanel extends JPanel implements KeyListener, ActionListener {

    // --- Game state ---
    private boolean isPlaying;
    private boolean gameStarted;
    private int score;
    private int remainingBricks;

    // --- Game timer ---
    private Timer gameTimer;
    private static final int TIMER_DELAY = 3;

    // --- Paddle properties ---
    private int paddleX;
    private static final int PADDLE_Y = 550;
    private static final int PADDLE_WIDTH = 100;
    private static final int PADDLE_HEIGHT = 8;
    private static final int PADDLE_SPEED = 20;

    // --- Ball properties ---
    private int ballX;
    private int ballY;
    private int ballDirX;
    private int ballDirY;
    private static final int BALL_SIZE = 20;

    // --- Brick layout ---
    private BrickLayout brickLayout;
    private static final int BRICK_ROWS = 3;
    private static final int BRICK_COLS = 7;

    // --- Window boundaries ---
    private static final int GAME_WIDTH = 692;
    private static final int GAME_HEIGHT = 592;
    private static final int BORDER_WIDTH = 3;

    // --- Colors ---
    private static final Color BG_COLOR = new Color(30, 30, 46);
    private static final Color BORDER_COLOR = new Color(108, 112, 134);
    private static final Color PADDLE_COLOR = new Color(166, 227, 161);
    private static final Color BALL_COLOR = new Color(249, 226, 175);
    private static final Color TEXT_COLOR = new Color(205, 214, 244);
    private static final Color SCORE_COLOR = new Color(137, 180, 250);
    private static final Color GAMEOVER_COLOR = new Color(243, 139, 168);
    private static final Color WIN_COLOR = new Color(166, 227, 161);

    /**
     * Initializes the game panel with default values.
     */
    public GamePanel() {
        brickLayout = new BrickLayout(BRICK_ROWS, BRICK_COLS);
        remainingBricks = BRICK_ROWS * BRICK_COLS;

        // Ball starting position and direction
        ballX = 120;
        ballY = 350;
        ballDirX = -1;
        ballDirY = -2;

        // Paddle starting position
        paddleX = 310;

        score = 0;
        isPlaying = false;
        gameStarted = false;

        // Set up keyboard input
        addKeyListener(this);
        setFocusable(true);
        setFocusTraversalKeysEnabled(false);

        // Start the game loop timer
        gameTimer = new Timer(TIMER_DELAY, this);
        gameTimer.start();
    }

    /**
     * Renders the entire game: background, borders, bricks, paddle, ball, and UI text.
     */
    @Override
    public void paint(Graphics g) {
        // Enable anti-aliasing for smoother rendering
        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // Draw dark background
        g.setColor(BG_COLOR);
        g.fillRect(0, 0, GAME_WIDTH, GAME_HEIGHT);

        // Draw bricks
        brickLayout.draw(g2d);

        // Draw borders (left, top, right)
        g.setColor(BORDER_COLOR);
        g.fillRect(0, 0, BORDER_WIDTH, GAME_HEIGHT);         // Left border
        g.fillRect(0, 0, GAME_WIDTH, BORDER_WIDTH);           // Top border
        g.fillRect(GAME_WIDTH - 1, 0, BORDER_WIDTH, GAME_HEIGHT);  // Right border

        // Draw score
        g.setColor(SCORE_COLOR);
        g.setFont(new Font("Segoe UI", Font.BOLD, 22));
        g.drawString("Score: " + score, 570, 30);

        // Draw paddle
        g.setColor(PADDLE_COLOR);
        g.fillRect(paddleX, PADDLE_Y, PADDLE_WIDTH, PADDLE_HEIGHT);

        // Draw ball
        g.setColor(BALL_COLOR);
        g.fillOval(ballX, ballY, BALL_SIZE, BALL_SIZE);

        // Show start message if game hasn't started yet
        if (!gameStarted && !isPlaying) {
            g.setColor(TEXT_COLOR);
            g.setFont(new Font("Segoe UI", Font.BOLD, 26));
            g.drawString("Press Enter to Start", 220, 300);

            g.setFont(new Font("Segoe UI", Font.PLAIN, 16));
            g.drawString("Use Arrow Keys to move the paddle", 210, 340);
        }

        // Show win message
        if (remainingBricks <= 0) {
            stopBall();
            g.setColor(WIN_COLOR);
            g.setFont(new Font("Segoe UI", Font.BOLD, 30));
            g.drawString("You Won! Score: " + score, 210, 300);

            g.setColor(TEXT_COLOR);
            g.setFont(new Font("Segoe UI", Font.PLAIN, 18));
            g.drawString("Press Enter to Play Again", 225, 345);
        }

        // Show game over message
        if (ballY > 570) {
            stopBall();
            g.setColor(GAMEOVER_COLOR);
            g.setFont(new Font("Segoe UI", Font.BOLD, 30));
            g.drawString("Game Over! Score: " + score, 195, 300);

            g.setColor(TEXT_COLOR);
            g.setFont(new Font("Segoe UI", Font.PLAIN, 18));
            g.drawString("Press Enter to Restart", 230, 345);
        }

        g.dispose();
    }

    /**
     * Stops the ball movement (used when game ends).
     */
    private void stopBall() {
        isPlaying = false;
        ballDirX = 0;
        ballDirY = 0;
    }

    /**
     * Game loop — updates ball position, checks collisions, and repaints.
     */
    @Override
    public void actionPerformed(ActionEvent e) {
        gameTimer.start();

        if (isPlaying) {
            // Check ball-paddle collision
            Rectangle ballRect = new Rectangle(ballX, ballY, BALL_SIZE, BALL_SIZE);
            Rectangle paddleRect = new Rectangle(paddleX, PADDLE_Y, PADDLE_WIDTH, PADDLE_HEIGHT);

            if (ballRect.intersects(paddleRect)) {
                ballDirY = -ballDirY;
            }

            // Check ball-brick collisions
            checkBrickCollisions();

            // Update ball position
            ballX += ballDirX;
            ballY += ballDirY;

            // Wall bouncing — left, right, and top walls
            if (ballX < 0) {
                ballDirX = -ballDirX;
            }
            if (ballX > GAME_WIDTH - BALL_SIZE) {
                ballDirX = -ballDirX;
            }
            if (ballY < 0) {
                ballDirY = -ballDirY;
            }
        }

        repaint();
    }

    /**
     * Checks if the ball collides with any active brick.
     * On collision: destroys the brick, updates score, and reverses ball direction.
     */
    private void checkBrickCollisions() {
        for (int row = 0; row < brickLayout.getRows(); row++) {
            for (int col = 0; col < brickLayout.getCols(); col++) {
                if (brickLayout.getBrickValue(row, col) > 0) {

                    int brickX = col * brickLayout.getBrickWidth() + brickLayout.getLeftOffset();
                    int brickY = row * brickLayout.getBrickHeight() + brickLayout.getTopOffset();

                    Rectangle brickRect = new Rectangle(brickX, brickY,
                            brickLayout.getBrickWidth(), brickLayout.getBrickHeight());
                    Rectangle ballRect = new Rectangle(ballX, ballY, BALL_SIZE, BALL_SIZE);

                    if (ballRect.intersects(brickRect)) {
                        brickLayout.destroyBrick(row, col);
                        remainingBricks--;
                        score += 5;

                        // Determine bounce direction based on collision side
                        boolean hitFromSide = (ballX + (BALL_SIZE - 1) <= brickRect.x)
                                || (ballX + 1 >= brickRect.x + brickRect.width);

                        if (hitFromSide) {
                            ballDirX = -ballDirX;
                        } else {
                            ballDirY = -ballDirY;
                        }

                        // Only handle one brick collision per frame
                        return;
                    }
                }
            }
        }
    }

    // --- Keyboard Input Handling ---

    @Override
    public void keyPressed(KeyEvent e) {
        // Move paddle right
        if (e.getKeyCode() == KeyEvent.VK_RIGHT) {
            if (paddleX >= (GAME_WIDTH - PADDLE_WIDTH)) {
                paddleX = GAME_WIDTH - PADDLE_WIDTH;
            } else {
                paddleX += PADDLE_SPEED;
                isPlaying = true;
            }
        }

        // Move paddle left
        if (e.getKeyCode() == KeyEvent.VK_LEFT) {
            if (paddleX <= 10) {
                paddleX = 10;
            } else {
                paddleX -= PADDLE_SPEED;
                isPlaying = true;
            }
        }

        // Restart game on Enter
        if (e.getKeyCode() == KeyEvent.VK_ENTER) {
            if (!isPlaying) {
                resetGame();
            }
        }
    }

    /**
     * Resets all game state to start a new game.
     */
    private void resetGame() {
        isPlaying = true;
        gameStarted = true;
        ballX = 120;
        ballY = 350;
        ballDirX = -1;
        ballDirY = -2;
        paddleX = 310;
        score = 0;
        remainingBricks = BRICK_ROWS * BRICK_COLS;
        brickLayout = new BrickLayout(BRICK_ROWS, BRICK_COLS);
        repaint();
    }

    @Override
    public void keyTyped(KeyEvent e) {
        // Not used
    }

    @Override
    public void keyReleased(KeyEvent e) {
        // Not used
    }
}
