import org.junit.jupiter.api.BeforeEach;
import org.testng.annotations.Test;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.testng.AssertJUnit.assertEquals;

class UserProcessorTest {

    private UserProcessor processor;

    @BeforeEach
    void setUp() {
        processor = new UserProcessor();
    }

    // TC01: Email hợp lệ
    @Test
    void testValidEmail_TC01() {
        // Arrange
        String input = "user@gmail.com";

        // Act
        String result = processor.processEmail(input);

        // Assert
        assertEquals("user@gmail.com", result);
    }

    // TC02: Email thiếu '@'
    @Test
    void testEmailMissingAtSymbol_TC02() {
        // Arrange
        String input = "usergmail.com";

        // Act & Assert
        assertThrows(IllegalArgumentException.class, () -> {
            processor.processEmail(input);
        });
    }

    // TC03: Email có '@' nhưng không có tên miền
    @Test
    void testEmailMissingDomain_TC03() {
        // Arrange
        String input = "user@";

        // Act & Assert
        assertThrows(IllegalArgumentException.class, () -> {
            processor.processEmail(input);
        });
    }

    // TC04: Chuẩn hóa email (lowercase)
    @Test
    void testNormalizeEmail_TC04() {
        // Arrange
        String input = "Example@Gmail.com";

        // Act
        String result = processor.processEmail(input);

        // Assert
        assertEquals("example@gmail.com", result);
    }
}