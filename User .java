public class User {
    private final String email;
    private final String phone;
    private final String salt;
    private final String passwordHash;

    public User(String email, String phone, String salt, String passwordHash) {
        this.email = email;
        this.phone = phone;
        this.salt = salt;
        this.passwordHash = passwordHash;
    }

    public String getEmail() { return email; }
    public String getPhone() { return phone; }
    public String getSalt() { return salt; }
    public String getPasswordHash() { return passwordHash; }
}
