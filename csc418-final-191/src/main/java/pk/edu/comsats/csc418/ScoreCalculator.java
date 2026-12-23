package pk.edu.comsats.csc418;
/** FA23-BSE-191: K=(191 mod 9)+2=4, C=191 mod 13=9. */
public final class ScoreCalculator {
    private static final int K = 4;
    private static final int C = 9;
    private ScoreCalculator() {}
    public static int score(int x) { return x * K + C; }
}
