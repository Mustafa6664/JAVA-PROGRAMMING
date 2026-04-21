interface LoginService {
    boolean login(String username, String password);
}

class EmailService implements LoginService {
    @Override
    public boolean login(String username, String password) {
        System.out.println("Logging into email");
        return true;
    }
}

class BankingService implements LoginService {
    @Override
    public boolean login(String username, String password) {
        System.out.println("Logging into bank account");
        return true;
    }
}

public class ServiceTest {
    public static void main(String[] args) {
        LoginService email = new EmailService();
        LoginService bank = new BankingService();

        email.login("user1", "pass1");
        bank.login("user2", "pass2");
    }
}