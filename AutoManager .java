import java.util.List;
import java.util.regex.Pattern;

public class AuthManager {
    private static final Pattern EMAIL_PATTERN = Pattern.compile("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");
    private static final Pattern PHONE_PATTERN = Pattern.compile("^\\+?[0-9]{10,15}$");
    private final FileHandler fileHandler;

    public AuthManager(FileHandler fileHandler) {
        this.fileHandler = fileHandler;
    }

    public void register(String email, String phone, char[] password, char[] confirmPassword) {
        email = clean(email).toLowerCase();
        phone = clean(phone);
        validateEmail(email);
        validatePhone(phone);
        validatePassword(password);
        if (!java.util.Arrays.equals(password, confirmPassword)) {
            throw new IllegalArgumentException("The passwords do not match.");
        }

        List<User> users = fileHandler.loadUsers();
        for (User user : users) {
            if (user.getEmail().equalsIgnoreCase(email)) {
                throw new IllegalArgumentException("An account with this email already exists.");
            }
            if (user.getPhone().equals(phone)) {
                throw new IllegalArgumentException("An account with this phone number already exists.");
            }
        }

        String salt = PasswordUtils.newSalt();
        String hash = PasswordUtils.hashPassword(password, salt);
        users.add(new User(email, phone, salt, hash));
        fileHandler.saveUsers(users);
    }

    public User login(String email, char[] password) {
        email = clean(email).toLowerCase();
        if (email.isEmpty() || password == null || password.length == 0) {
            throw new IllegalArgumentException("Enter your email and password.");
        }
        for (User user : fileHandler.loadUsers()) {
            if (user.getEmail().equalsIgnoreCase(email)
                    && PasswordUtils.verifyPassword(password, user.getSalt(), user.getPasswordHash())) {
                return user;
            }
        }
        throw new IllegalArgumentException("Incorrect email or password.");
    }

    public void resetPassword(String email, String phone, char[] newPassword, char[] confirmPassword) {
        email = clean(email).toLowerCase();
        phone = clean(phone);
        validateEmail(email);
        validatePhone(phone);
        validatePassword(newPassword);
        if (!java.util.Arrays.equals(newPassword, confirmPassword)) {
            throw new IllegalArgumentException("The new passwords do not match.");
        }

        List<User> users = fileHandler.loadUsers();
        for (int i = 0; i < users.size(); i++) {
            User user = users.get(i);
            if (user.getEmail().equalsIgnoreCase(email) && user.getPhone().equals(phone)) {
                String salt = PasswordUtils.newSalt();
                String hash = PasswordUtils.hashPassword(newPassword, salt);
                users.set(i, new User(user.getEmail(), user.getPhone(), salt, hash));
                fileHandler.saveUsers(users);
                return;
            }
        }
        throw new IllegalArgumentException("The email and phone number do not match an account.");
    }

    private static void validateEmail(String email) {
        if (!EMAIL_PATTERN.matcher(email).matches()) {
            throw new IllegalArgumentException("Enter a valid email address.");
        }
    }

    private static void validatePhone(String phone) {
        if (!PHONE_PATTERN.matcher(phone).matches()) {
            throw new IllegalArgumentException("Enter a phone number with 10–15 digits (optional + at the start).");
        }
    }

    private static void validatePassword(char[] password) {
        if (password == null || password.length < 8) {
            throw new IllegalArgumentException("Password must contain at least 8 characters.");
        }
        boolean upper = false, lower = false, digit = false, symbol = false;
        for (char c : password) {
            if (Character.isUpperCase(c)) upper = true;
            else if (Character.isLowerCase(c)) lower = true;
            else if (Character.isDigit(c)) digit = true;
            else symbol = true;
        }
        if (!upper || !lower || !digit || !symbol) {
            throw new IllegalArgumentException("Password needs an uppercase letter, lowercase letter, number and symbol.");
        }
    }

    private static String clean(String value) {
        return value == null ? "" : value.trim();
    }
}
