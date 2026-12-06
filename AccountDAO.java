import java.io.*;
import java.util.*;

public class AccountDAO {
    private String fileName = "accounts.txt";
    private List<BankAccount> accounts = new ArrayList<>();

    public AccountDAO() { loadFromFile(); }
    public List<BankAccount> getAll() { return accounts; }

    public BankAccount findByNumber(String accNo) {
        for (BankAccount a : accounts) {
            if (a.getAccountNumber().equals(accNo)) return a;
        }
        return null;
    }

    public boolean addAccount(BankAccount acc) {
        if (findByNumber(acc.getAccountNumber()) != null) return false;
        accounts.add(acc);
        saveToFile();
        return true;
    }

    public void updateAccount(BankAccount acc) { saveToFile(); }

    private void loadFromFile() {
        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] p = line.split(",");
                accounts.add(new BankAccount(p[0], p[1], p[2], Double.parseDouble(p[3])));
            }
        } catch (Exception e) { }
    }

    private void saveToFile() {
        try (PrintWriter pw = new PrintWriter(new FileWriter(fileName))) {
            for (BankAccount a : accounts) pw.println(a.toString());
        } catch (Exception e) { e.printStackTrace(); }
    }
}