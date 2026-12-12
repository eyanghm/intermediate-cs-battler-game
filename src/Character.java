/**
 * One fighter in a battle. Both the player's fighter and the enemy's fighter
 * are Characters.
 */
public class Character {

    private String name;
    private int health;
    private int maxHp;
    private double height;
    private int level;
    private String type; // TODO (Type team): change to Type
    private int attack;
    private int speed;
    private Sprite sprite;
    // TODO (Move team): move1, move2, move3
    // TODO (StatusEffect team): status
    // TODO (HeldItem team): heldItem

    /** Creates a Character at full health (health starts equal to maxHp). */
    public Character(String name, int maxHp, double height, int level,
            String type, int attack, int speed) {
        setName(name);
        setMaxHp(maxHp);
        this.health = maxHp;
        setHeight(height);
        setLevel(level);
        setType(type);
        setAttack(attack);
        setSpeed(speed);
        this.sprite = new Sprite(new String[] { "  (o_o)  ", "  <)   )╯", "  /   >  " }, 9, 3, 0, 0);
    }

    // ----- accessors -----

    public String getName() {
        return name;
    }

    public int getHealth() {
        return health;
    }

    public int getMaxHp() {
        return maxHp;
    }

    public double getHeight() {
        return height;
    }

    public int getLevel() {
        return level;
    }

    public String getType() { // TODO (Type team): return a Type
        return type;
    }

    public int getAttack() {
        return attack;
    }

    public int getSpeed() {
        return speed;
    }

    /** True when this Character has 0 health. */
    public boolean isFainted() {
        return health == 0;
    }

    // ----- mutators -----

    public void setName(String name) {
        Utility.validateNotNull(name);
        this.name = name;
    }

    /** Sets health, kept between 0 and maxHp. */
    public void setHealth(int health) {
        if (health < 0) {
            this.health = 0;
        } else if (health > maxHp) {
            this.health = maxHp;
        } else {
            this.health = health;
        }
    }

    public void setMaxHp(int maxHp) {
        if (maxHp <= 0) {
            throw new IllegalArgumentException("maxHp must be greater than 0: " + maxHp);
        }
        this.maxHp = maxHp;
    }

    public void setHeight(double height) {
        if (height < 0) {
            throw new IllegalArgumentException("height cannot be negative: " + height);
        }
        this.height = height;
    }

    public void setLevel(int level) {
        Utility.validateNonNegative(level);
        this.level = level;
    }

    public void setType(String type) { // TODO (Type team): take a Type
        Utility.validateNotNull(type);
        this.type = type;
    }

    public void setAttack(int attack) {
        Utility.validateNonNegative(attack);
        this.attack = attack;
    }

    public void setSpeed(int speed) {
        Utility.validateNonNegative(speed);
        this.speed = speed;
    }

    // ----- provided battle methods -----

    /** Lowers health by amount, never below 0. */
    public void takeDamage(int amount) {
        Utility.validateNonNegative(amount);
        // TODO (HeldItem team): reduce amount with the held item before subtracting
        setHealth(health - amount);
        // TODO (Sprites): animate the hit for the sprites
    }

    /**
     * TEMPORARY so the battle runs on day 1: deals about this Character's attack in
     * damage.
     * Move team: delete this method, and its call in Battle, once execute() works.
     */
    public void basicAttack(Character target) {
        int damage = (int) (attack * (0.85 + Math.random() * 0.15));
        System.out.println(name + " attacks " + target.getName() + " for " + damage + " damage!");
        target.takeDamage(damage);
    }

    // =====================================================================
    // STUBS: each team replaces the body of its own methods below.
    // =====================================================================

    // ----- Move team -----

    /**
     * Returns move 1, 2, or 3. Throws an IllegalArgumentException for any other
     * number.
     */
    public Move getMove(int number) {
        // TODO (Move team)
        return null;
    }

    /** Raises attack or speed by amount. (The UsableItem team uses this too.) */
    public void increaseStat(StatType stat, int amount) {
        // TODO (Move team)
    }

    // ----- UsableItem team -----

    /**
     * Raises health by amount, never above maxHp. A fainted Character can't be
     * healed.
     */
    public void heal(int amount) {
        // TODO (UsableItem team)
    }

    // ----- StatusEffect team -----

    /** Gives this Character a copy of effect. Returns false if it didn't work. */
    public boolean applyStatus(StatusEffect effect) {
        // TODO (StatusEffect team)
        // TODO (HeldItem team): add the blocking check at the very top
        return false;
    }

    /** Removes this Character's status. */
    public void clearStatus() {
        // TODO (StatusEffect team)
    }

    /**
     * Runs the status at the start of this Character's turn. False means skip the
     * turn.
     */
    public boolean canAct() {
        // TODO (StatusEffect team)
        return true;
    }

    // ----- HeldItem team -----

    /** Returns this Character's held item, or null if it has none. */
    public HeldItem getHeldItem() {
        // TODO (HeldItem team)
        return null;
    }

    /** Gives this Character a held item (null means no item). */
    public void setHeldItem(HeldItem item) {
        // TODO (HeldItem team)
    }
    
    // ------ Sprite ------ 
    public Sprite getSprite() {
        return sprite;
    }

    /** Gives this Character new art. */
    public void setSprite(Sprite sprite) {   
        Utility.validateNotNull(sprite);
        this.sprite = sprite;
    }

    // =====================================================================

    public String toString() {
        return "\n"
                + "+---------------------------------------+\n"
                + "|           CHARACTER PROFILE \t\t|\n"
                + "+---------------------------------------+\n"
                + "|\t\t\t\t\t|\n"
                + "|🔷NAME:      " + name + "\t\t\t|\n"
                + "|🔥TYPE:      " + type + "\t\t\t|\n"
                + "|🌊LEVEL:     " + level + "\t\t\t|\n"
                + "|\t\t\t\t\t|\n"
                + "+---------------------------------------+\n"
                + "|            Vital Statistics\t\t|\n"
                + "+---------------------------------------+\n"
                + "|🔋HEALTH:    " + health + "HP\t\t\t|\n"
                + "|✅STATUS:    " + (!isFainted() ? "ALIVE\t\t\t|" : "DEFEATED\t\t\t|") + "\n"
                + "|📏HEIGHT:    " + height + "m\t\t\t|\n"
                + "|🔪ATTACK:    " + attack + "\t\t\t|\n"
                + "+---------------------------------------+\n";
    }
}
