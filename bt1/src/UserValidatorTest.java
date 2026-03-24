import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class UserValidatorTest {
    @Test
    void testValidUsername_TC01() {
        UserValidator validator = new UserValidator();
        String input = "user123";
        boolean result = validator.isValidUsername(input);
        assertTrue(result);
    }
    @Test
    void testInvalidUsername_TC02() {
        UserValidator validator = new UserValidator();
        String input = "abc";
        boolean result = validator.isValidUsername(input);
        assertFalse(result);
    }

    @Test
    void testInvalidUsername_TC03() {
        UserValidator validator = new UserValidator();
        String input = "user name";
        boolean result = validator.isValidUsername(input);
        assertFalse(result);
    }

}
