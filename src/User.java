public class User {
    private int id;
    private String username;
    private String password;
    private String email;

    public User(int id, String username, String password, String email) {
        this.id = id;
        this.username = username;
        setPassword(password);
        setEmail(email);
    }

    public int getId() {
        return id;
    }

    public String getUsername() {
        return username;
    }

    public String getEmail() {
        return email;
    }

    public void setPassword(String password) {
        if (password == null || password.trim().isEmpty()) {
            System.out.println("Mật khẩu không được rỗng");
        } else {
            this.password = password;
        }
    }

    public void setEmail(String email) {
        if (email != null && email.contains("@")) {
            this.email = email;
        } else {
            System.out.println("Email không hợp lệ");
        }
    }

    public void displayInfo() {
        System.out.println("ID: " + id);
        System.out.println("Username: " + username);
        System.out.println("Email: " + email);
        System.out.println("Password: ******");
        System.out.println("-----------------------");
    }

    static void main(String[] args) {
        User u1 = new User(1, "admin", "123456", "admin@gmail.com");
        u1.displayInfo();
        User u2 = new User(2, "user1", "abcdef", "user1gmail.com");
        u2.displayInfo();
        User u3 = new User(3, "user2", "", "user2@gmail.com");
        u3.displayInfo();
        u3.setPassword("newpass123");
        u3.setEmail("user2@ptit.edu.vn");
        u3.displayInfo();
    }
}
