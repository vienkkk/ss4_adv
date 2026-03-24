public class UserValidator {
    public boolean isValidUsername(String username) {
        if (username == null) return false;
        if (username.length() < 5) return false;
        if (username.contains(" ")) return false;
        return username.matches("[A-Za-z0-9]+");
    }
}
