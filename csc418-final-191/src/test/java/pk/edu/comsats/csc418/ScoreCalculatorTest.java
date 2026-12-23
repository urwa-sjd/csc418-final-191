package pk.edu.comsats.csc418;
import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;
class ScoreCalculatorTest {
    @Test void scoresZero() { assertEquals(9, ScoreCalculator.score(0)); }
    @Test void scoresPositiveInput() { assertEquals(29, ScoreCalculator.score(5)); }
    @Test void scoresNegativeInput() { assertEquals(-3, ScoreCalculator.score(-3)); }
    @Test void scoresAnotherInput() { assertEquals(17, ScoreCalculator.score(2)); }
}
