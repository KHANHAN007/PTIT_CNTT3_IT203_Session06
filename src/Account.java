public class Account {
    private String username;
    private String password;
    private String email;

    public Account(String username, String password, String email) {
        this.username = username;
        this.password = password;
        this.email = email;
    }

    public void changePassword(String newPass) {
        this.password = newPass;
        System.out.println("Đổi mật khẩu thành công!");
    }

    public void displayInfo() {
        System.out.println("Username: " + username);
        System.out.println("Email: " + email);
        System.out.println("Password: ******");
        System.out.println("----------------------");
    }

    static void main() {
        Account account = new Account("admin", "123456", "a@gmail.com");
        account.displayInfo();

        account.changePassword("newpassword");
        account.displayInfo();
    }
}


