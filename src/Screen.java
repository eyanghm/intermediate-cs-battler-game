import java.io.ByteArrayOutputStream;
import java.io.OutputStream;
import java.io.PrintStream;
import java.util.ArrayList;

/**
 * The text-based battle screen UI.
 *
 * Battle creates one Screen and calls render() at the start of every turn.
 * render() reads each Character's CURRENT values through its getters, so the
 * screen is always up to date and no other class has to tell the Screen when
 * something changes. (The one exception is Sprite.animateHit()).
 *
 * System.out.println() can still be used for messages like "Sproutle used
 * Tackle!" by printing to the Screen's LogStream.
 * The Screen remembers the last LOG_LINES lines printed and shows them under
 * the picture, so they are still there after the screen is redrawn.
 */
public class Screen {

    public static final int WIDTH = 80; // columns inside the border
    public static final int HEIGHT = 20; // rows inside the border

    private static final int INFO_WIDTH = 28;
    private static final int LOG_LINES = 8;

    // (remove the clear code if your console shows strange symbols like [H[2J
    // instead of clearing)
    private static final String CLEAR_CODE = "\033[H\033[2J";

    private final Player player;
    private final Player enemy;
    private final PrintStream terminal; // the real System.out
    private final ArrayList<String> log; // the most recent lines printed

    /** Sets up the screen and places both fighters' Sprites. */
    public Screen(Player player, Player enemy) {
        if (player == null || enemy == null) {
            throw new IllegalArgumentException("Screen needs both a player and an enemy");
        }
        this.player = player;
        this.enemy = enemy;
        this.log = new ArrayList<String>();
        player.getCharacter().getSprite().setScreen(this);
        enemy.getCharacter().getSprite().setScreen(this);

        // From now on, everything printed still goes to the terminal, and a copy of
        // each line is saved to the log.
        this.terminal = System.out;
        System.setOut(new PrintStream(new LogStream(), true));
    }

    /**
     * Clears the terminal and draws both fighters, their stats, and the recent log.
     */
    public void render() {
        char[][] canvas = new char[HEIGHT][WIDTH];
        for (int row = 0; row < HEIGHT; row++) {
            for (int col = 0; col < WIDTH; col++) {
                canvas[row][col] = ' ';
            }
        }

        Sprite enemySprite = enemy.getCharacter().getSprite();
        Sprite playerSprite = player.getCharacter().getSprite();
        // TODO (Sprites): fix this to use the actual sprite's width and height instead of hardcoding it.
        int SPRITE_WIDTH = 14;
        int SPRITE_HEIGHT = 6;
        // set the enemy sprite's location at the top right in this file, the player
        // at the bottom left.
        draw(canvas, enemySprite, WIDTH - SPRITE_WIDTH - 3, 3);
        draw(canvas, playerSprite, 3, HEIGHT - SPRITE_HEIGHT - 1);
        drawInfo(canvas, enemy, 1, 1);
        drawInfo(canvas, player, WIDTH - INFO_WIDTH - 1, HEIGHT - 4);
        

        StringBuilder frame = new StringBuilder();
        frame.append(CLEAR_CODE);
        // log before the picture so it doesn't get cut off if the terminal is too small
        for (String line : log) {
            frame.append(line).append("\n");
        }
        String border = "+" + "-".repeat(WIDTH) + "+\n";
        frame.append(border);
        for (char[] row : canvas) {
            frame.append("|").append(row).append("|\n");
        }
        frame.append(border);

        terminal.print(frame);
        terminal.flush();
    }

    /** Waits for ms milliseconds. Used for animation. */
    public static void pause(int ms) {
        try {
            Thread.sleep(ms);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    /**
     * Draws a fighter's name, level, type, and HP bar with its top-left at (col,
     * row).
     */
    private void drawInfo(char[][] canvas, Player owner, int col, int row) {
        Character c = owner.getCharacter();
        writeText(canvas, col, row, c.getName() + " (" + owner.getName() + ")  Lv" + c.getLevel());
        writeText(canvas, col, row + 1, "HP:" + c.getHealth() + "/" + c.getMaxHp());
        writeText(canvas, col, row + 2, c.getType() + (c.isFainted() ? "  FAINTED" : ""));
        // TODO (StatusEffect team, optional): show the status's name on row + 2
    }

    /**
     * Copies the picture onto canvas with its top-left corner at (x, y).
     * Spaces are see-through, and any part that falls off the canvas is cut off.
     */
    
    static int cycle = 0; // TODO (Sprites): remove cycle when the sprite's offsets are used for more interesting animation
    private void draw(char[][] canvas, Sprite sprite, int x, int y) {
        // TODO (Sprites): load the sprite art onto the canvas at (x, y)
        String[] art = {
                "LOAD",
                "SPRITE",
                "o.o",
                "HERE" };
        for (int row = 0; row < art.length; row++) {
            for (int col = 0; col < art[row].length(); col++) {
                char c = art[row].charAt(col);
                int canvasRow = y + cycle + row; // TODO (Sprites): add the sprite's offsetX and offsetY to x and y
                int canvasCol = x + col;
                boolean onCanvas = canvasRow >= 0 && canvasRow < canvas.length
                        && canvasCol >= 0 && canvasCol < canvas[canvasRow].length;
                if (c != ' ' && onCanvas) {
                    canvas[canvasRow][canvasCol] = c;
                }
            }
        }
        cycle = (cycle + 1) % 3; 
    }

    /**
     * Writes text onto the canvas starting at (col, row), cutting off anything past
     * the edge.
     */
    private static void writeText(char[][] canvas, int col, int row, String text) {
        if (row < 0 || row >= canvas.length) {
            return;
        }
        for (int i = 0; i < text.length() && col + i < canvas[row].length; i++) {
            if (col + i >= 0) {
                canvas[row][col + i] = text.charAt(i);
            }
        }
    }

    /**
     * Stands in for System.out: passes everything through to the real terminal and
     * saves each finished line to the log.
     */
    private class LogStream extends OutputStream {
        private final ByteArrayOutputStream currentLine = new ByteArrayOutputStream();

        @Override
        public void write(int b) {
            write(new byte[] { (byte) b }, 0, 1);
        }

        @Override
        public void write(byte[] bytes, int offset, int length) {
            terminal.write(bytes, offset, length);
            terminal.flush(); // so prompts like "Enter a number:" show up right away
            for (int i = offset; i < offset + length; i++) {
                if (bytes[i] == '\n') {
                    log.add(currentLine.toString());
                    if (log.size() > LOG_LINES) {
                        log.remove(0);
                    }
                    currentLine.reset();
                } else if (bytes[i] != '\r') {
                    currentLine.write(bytes[i]);
                }
            }
        }

        @Override
        public void flush() {
            terminal.flush();
        }
    }
}
