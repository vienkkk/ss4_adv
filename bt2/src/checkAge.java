import org.testng.annotations.Test;

import static org.testng.AssertJUnit.assertFalse;
import static org.testng.AssertJUnit.assertTrue;

public class checkAge {
    @Test
    void testCase(){
        UserService us = new UserService();
        int age =20;
        boolean result = us.checkRegistrationAge(age);
        assertTrue(result);

    }
    @Test
    void testInvalidAge_TC02() {
        // Arrange
        UserService service = new UserService();
        int age = 15;

        // Act
        boolean result = service.checkRegistrationAge(age);

        // Assert
        assertFalse(result);
    }
}
