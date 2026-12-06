public class BankingService {
    private AccountDAO dao = new AccountDAO();

    public boolean createAccount(String accNo, String name, String type, double balance) {
        return dao.addAccount(new BankAccount(accNo, name, type, balance));
    }

    public BankAccount searchAccount(String accNo) {
        return dao.findByNumber(accNo);
    }

    public boolean deposit(String accNo, double amount) {
        BankAccount a = dao.findByNumber(accNo);
        if (a == null || amount <= 0) return false;
        a.setBalance(a.getBalance() + amount);
        dao.updateAccount(a);
        return true;
    }

    public boolean withdraw(String accNo, double amount) {
        BankAccount a = dao.findByNumber(accNo);
        if (a == null || amount <= 0 || a.getBalance() < amount) return false;
        a.setBalance(a.getBalance() - amount);
        dao.updateAccount(a);
        return true;
    }

    public boolean transfer(String from, String to, double amount) {
        BankAccount f = dao.findByNumber(from);
        BankAccount t = dao.findByNumber(to);
        if (f == null || t == null || f.getBalance() < amount || amount <= 0) return false;
        f.setBalance(f.getBalance() - amount);
        t.setBalance(t.getBalance() + amount);
        dao.updateAccount(f);
        return true;
    }

    public java.util.List<BankAccount> getAllAccounts() {
        return dao.getAll();
    }
}