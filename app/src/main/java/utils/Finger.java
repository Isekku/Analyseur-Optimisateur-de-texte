package utils;

public enum Finger {
    INDEX,
    MIDDLE,
    RING,
    LITTLE,
    THUMB;

    public static Finger getFinger(char s) {
        switch (s) {
            case '1', 'A':
                return THUMB;
            case '2', 'B':
                return INDEX;
            case '3', 'C':
                return MIDDLE;
            case '4', 'D':
                return RING;
            case '5', 'E':
                return LITTLE;
            default:
                throw new IllegalArgumentException("Invalid finger: " + s);
        }
    }

    public static boolean isRest(char s) {
        return s >= 65 && s <= 69;
    }
}
