package brickbreaker;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Graphics2D;

/**
 * Generates and manages the brick layout for the game.
 * Stores brick states in a 2D grid where 1 = active brick, 0 = destroyed.
 * 
 * @author Aniket Chaudhari
 */
public class BrickLayout {

    private int[][] bricks;
    private int brickWidth;
    private int brickHeight;

    // Layout positioning constants
    private static final int LEFT_OFFSET = 80;
    private static final int TOP_OFFSET = 50;
    private static final int TOTAL_BRICK_AREA_WIDTH = 540;
    private static final int TOTAL_BRICK_AREA_HEIGHT = 150;

    // Colors for different rows of bricks
    private static final Color[] ROW_COLORS = {
        new Color(231, 76, 60),    // Red
        new Color(46, 204, 113),   // Green
        new Color(52, 152, 219),   // Blue
        new Color(155, 89, 182),   // Purple
        new Color(241, 196, 15),   // Yellow
    };

    /**
     * Creates a brick layout with the specified number of rows and columns.
     * All bricks start as active (value = 1).
     * 
     * @param rows  Number of rows of bricks
     * @param cols  Number of columns of bricks
     */
    public BrickLayout(int rows, int cols) {
        bricks = new int[rows][cols];

        // Initialize all bricks as active
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                bricks[i][j] = 1;
            }
        }

        // Calculate individual brick dimensions based on available space
        brickWidth = TOTAL_BRICK_AREA_WIDTH / cols;
        brickHeight = TOTAL_BRICK_AREA_HEIGHT / rows;
    }

    /**
     * Draws all active bricks on the screen.
     * Each row gets a different color for visual variety.
     */
    public void draw(Graphics2D g) {
        for (int row = 0; row < bricks.length; row++) {
            for (int col = 0; col < bricks[0].length; col++) {
                if (bricks[row][col] > 0) {
                    int x = col * brickWidth + LEFT_OFFSET;
                    int y = row * brickHeight + TOP_OFFSET;

                    // Fill brick with row-specific color
                    Color brickColor = ROW_COLORS[row % ROW_COLORS.length];
                    g.setColor(brickColor);
                    g.fillRect(x, y, brickWidth, brickHeight);

                    // Draw brick border for 3D effect
                    g.setStroke(new BasicStroke(2));
                    g.setColor(brickColor.darker());
                    g.drawRect(x, y, brickWidth, brickHeight);
                }
            }
        }
    }

    /**
     * Marks a brick as destroyed (sets its value to 0).
     */
    public void destroyBrick(int row, int col) {
        bricks[row][col] = 0;
    }

    /**
     * Returns the value of a brick at the given position.
     */
    public int getBrickValue(int row, int col) {
        return bricks[row][col];
    }

    // --- Getters ---

    public int getRows() {
        return bricks.length;
    }

    public int getCols() {
        return bricks[0].length;
    }

    public int getBrickWidth() {
        return brickWidth;
    }

    public int getBrickHeight() {
        return brickHeight;
    }

    public int getLeftOffset() {
        return LEFT_OFFSET;
    }

    public int getTopOffset() {
        return TOP_OFFSET;
    }
}
