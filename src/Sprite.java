/**
 * Write out this class.
 * See the "Sprite" section of the README.md for the full spec.
 */
public class Sprite {
    private String[] art;
    private int width;
    private int height;
    private int offsetX;
    private int offsetY;
    private Screen screen;

    

    public Sprite(String[] art, int width, int height, int offsetX, int offsetY) {
        if (art == null || art.length == 0) {
            throw new IllegalArgumentException("Art cannot be null or empty.");
        }

        if (width <= 0 || height <= 0) {
            throw new IllegalArgumentException("Width and height must be greater than 0.");
        }

        for (String line : art) {
            if (line.length() != width) {
                throw new IllegalArgumentException("All lines in art must have the same width.");
            }
        }

        int longestLineLength = 0;
        for (String line : art) {
            if (line.length() > longestLineLength) {
                longestLineLength = line.length();
            }
        }

        
        this.width = longestLineLength;
        this.height = art.length;
        this.art = art;
        this.offsetX = offsetX;
        this.offsetY = offsetY;
    }

    private void validateArt(String[] art) {
        if (width <= 0 || height <= 0) {
            throw new IllegalArgumentException("Width and height must be greater than 0.");
        }

        if(height >= Screen.HEIGHT) {
            throw new IllegalArgumentException("Height cannot exceed screen height");
        }

        if(width >= Screen.WIDTH / 2) {
            throw new IllegalArgumentException("Width cannot exceed half of screen width");
        }
    }
    
    public String[] getArt() {
        return art;
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

    public int getOffsetX() {
        return offsetX;
    }

    public int getOffsetY() {
        return offsetY;
    }

    public void setScreen(Screen screen) {
        this.screen = screen;
    }

    public void animateHit() {
        if (screen == null) {
            throw new IllegalStateException("Screen is not set for this sprite.");
        }

        int[] movementPatternX = {2, -1, 0, 1}; 
        int[] movementPatternY = {0, 1, -1, 0};
        for (int i = 0; i < movementPatternX.length; i++) {
            offsetX += movementPatternX[i];
            offsetY += movementPatternY[i];
            screen.render();
            Screen.pause(60);
        }

        offsetX = 0;
        offsetY = 0;
        screen.render();
    }


    // TODO (Sprites): instance variables, constructor(s), validators, methods, toString()
}
