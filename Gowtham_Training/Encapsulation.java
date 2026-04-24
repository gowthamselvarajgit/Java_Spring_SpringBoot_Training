import java.util.*;

class BankAccount{
    private String accountHolderName;
    private double balance;

    public BankAccount(String accountHolderName, double balance){
        this.accountHolderName = accountHolderName;
        this.balance = balance;
    }

    public void setAccountHolderName(String accountHolderName){
        this.accountHolderName = accountHolderName;
    }

    public String getAccountHolderName(){
        return accountHolderName;
    }

    public void setBalance(double balance){
        this.balance = balance;
    }

    public double getBalance(){
        return balance;
    }

}
public class Encapsulation{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the Account Holder Name: ");
        String accountHolderName = sc.nextLine();

        System.out.println("Enter the Bank Balance: ");
        double balance = sc.nextDouble();

        BankAccount gowtham = new BankAccount(accountHolderName, balance);
        gowtham.setAccountHolderName("Gowtham Selvaraj");
        gowtham.setBalance(10000000.00);

        System.out.println("Gowtham's Bank Details: ");
        System.out.println("Account Holder Name: " + gowtham.getAccountHolderName());
        System.out.println("Account Balance: " + gowtham.getBalance());

    }
}