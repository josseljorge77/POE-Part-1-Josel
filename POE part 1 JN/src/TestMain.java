import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class TestMain {

    @Test
    public void TestUsernameCorrectlyFormatted() {
        Login system = new Login();

        system.username = "KyL_1";
        system.password = "Test123!@;";
        system.phonenumber = "+27638399070";

        String result = system.returnLoginStatus("KyL_1", "Test123!@;");
        Assertions.assertEquals("Welcome KyL_1 it is great to see you again.", result);
    }

    @Test
    public void TestUsernameIncorrectlyFormatted() {
        Login system = new Login();
        boolean result = system.checkUserName("Kyle!!!!!!!");
        Assertions.assertFalse(result);
    }

    @Test
    public void TestPasswordCorrectlyFormatted() {
        Login system = new Login();
        boolean result = system.checkPasswordComplexity("Ch&&sec@ke99!");
        Assertions.assertTrue(result);
    }

    @Test
    public void TestPasswordIncorrectlyFormatted() {
        Login system = new Login();
        boolean result = system.checkPasswordComplexity("password");
        Assertions.assertFalse(result);
    }

    @Test
    public void TestCellphoneCorrectlyFormatted() {
        Login system = new Login();
        boolean result = system.checkCellPhoneNumber("+27838968976");
        Assertions.assertTrue(result);
    }

    @Test
    public void TestCellphoneIncorrectlyFormatted() {
        Login system = new Login();
        boolean result = system.checkCellPhoneNumber("08966553");
        Assertions.assertFalse(result);
    }

    @Test
    public void TestLoginSuccessful() {
        Login system = new Login();

        system.username = "KyL_1";
        system.password = "Test123!@:";
        system.phonenumber = "+27638399070";

        boolean result = system.loginUser("KyL_1", "Test123!@:");
        Assertions.assertTrue(result);
    }

    @Test
    public void TestLoginFailed() {
        Login system = new Login();

        system.username = "KyL_1";
        system.password = "Test123!@:";
        system.phonenumber = "+27638399070";

        boolean result = system.loginUser("KyL_1", "WrongPassword");
        Assertions.assertFalse(result);
    }
}
