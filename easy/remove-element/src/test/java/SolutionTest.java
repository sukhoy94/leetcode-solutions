import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class SolutionTest {
    @Test
    @DisplayName("Return 0 for an empty array")
    void shouldReturnZeroForEmptyArray() {
        // Arrange
        Solution solution = new Solution();

        // Act
        int result = solution.removeElement(new int[]{}, 5);

        // Assert
        assertEquals(0, result, "It should be 0 for an empty array");
    }

    @Test
    @DisplayName("Return correct length")
    void shouldReturnCorrectLengthWhenValueIsPresent() {
        // Arrange
        Solution solution = new Solution();

        // Act
        int result = solution.removeElement(new int[]{1,2,3,3,3,4,3}, 3);

        // Assert
        assertEquals(3, result);
    }
}
