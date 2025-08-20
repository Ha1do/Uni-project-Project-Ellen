package sk.tuke.kpi.oop.game;

public enum Direction {
    NORTH(0, 1, 0), // ^
    WEST(-1, 0, 90), // <-
    SOUTH(0, -1, 180),
    EAST(1, 0, 270),  // ->
    NORTHEAST(1, 1, 315), // Diagonal up-right
    NORTHWEST(-1, 1, 45), // Diagonal up-left
    SOUTHEAST(1, -1, 225), // Diagonal down-right
    SOUTHWEST(-1, -1, 135), // Diagonal down-left
    NONE(0, 0, 0);

    private final int dx;
    private final int dy;
    private final float angle;

    Direction(int dx, int dy, float angle) {
        this.dx = dx;
        this.dy = dy;
        this.angle = angle;
    }

    public int getDx() {
        return dx;
    }

    public int getDy() {
        return dy;
    }

    public float getAngle() {
        return angle;
    }

    public static Direction fromAngle(float angle) {
        for (Direction direction : values()) {
            if (direction.getAngle() == angle) {
                return direction;
            }
        }
        return null;
    }

//    private static final Map<Set<Direction>, Direction> COMBINATIONS = Map.of(
//        Set.of(NORTH, EAST), NORTHEAST,
//        Set.of(NORTH, WEST), NORTHWEST,
//        Set.of(SOUTH, EAST), SOUTHEAST,
//        Set.of(SOUTH, WEST), SOUTHWEST,
//        Set.of(NORTH, SOUTH), NONE,
//        Set.of(EAST, WEST), NONE
//    );

    public Direction combine(Direction other) {
        if (this == NONE) return other;
        if (other == NONE) return this;

        int combinedDx = this.dx + other.dx;
        int combinedDy = this.dy + other.dy;

        combinedDx = Integer.compare(combinedDx, 0);
        combinedDy = Integer.compare(combinedDy, 0);

        for (Direction direction : Direction.values()) {
            if (direction.dx == combinedDx && direction.dy == combinedDy) {
                return direction;
            }
        }

        return NONE;
    }
}
