
import java.util.ArrayList;

public class BankAccount {
    private String accountNumber, accountHolder;
    private double balance;
    ArrayList<String> transactionHistory = new ArrayList<>();

    public BankAccount(String _accountNumber, String _accountHolder) {
        this.accountNumber=_accountNumber;
        this.accountHolder=_accountHolder;
        this.balance=0.0;
        this.transactionHistory.clear();
    }

    public void deposit(double _amount){
        if(_amount>0){
            this.balance+=_amount;
            this.transactionHistory.add("Deposit: +$"+_amount);
        }else{
            System.out.println("Please enter a valid number!");
        }
    }

    public void withdraw(double _amount){
        if(_amount>=this.balance){
            this.balance-=_amount;
            this.transactionHistory.add("Withdrawal: -$"+_amount);
        }else{
            System.out.println("Insufficient balance");
        }
    }

    public double getBalance(){
        return this.balance;
    }

    public void displayAccountSummary(){
        System.out.println("Account Number: "+this.accountNumber);
        System.out.println("Account Holder: "+this.accountHolder);
        System.out.println("Current Balance: "+this.balance);
        
        int HistorySize = this.transactionHistory.size();
        for (int i = HistorySize; i > HistorySize-5; i--) System.out.println(this.transactionHistory.get(i-1));
    }
}
