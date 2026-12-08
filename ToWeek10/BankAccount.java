package ToWeek10;

class OtherBankAccount
{
    private String accountHolder;
    private float balance;

    public OtherBankAccount()
    {   
        System.out.println("--- Default Constructor Account ---");
        accountHolder = "Unknown";
        balance = 0.0f;
    }
    public OtherBankAccount(String accountHolder, float balance)
    {
        System.out.println("--- Parameterized Constructor Account ---");
        this.accountHolder = accountHolder;
        this.balance = balance;
    }
    public void setAccountHolder(String a)
    {   
        accountHolder = a;
    }
    public String getAccountHolder()
    {
        return accountHolder;
    }
    public void setBalance(float b)
    {   
        System.out.println();
        if(b >= 0)
        {
            balance = b;
            System.out.println("--- Testing setBalance() ---");
            System.out.println("Updating " + accountHolder + "'s " + "balance to $" + b + "...");
            System.out.println("Updated balance: $" + b);
        }
        else
        {
            System.out.println("Attempting to set " + accountHolder + "'s " + "balance to $" + b + "... "); 
            System.out.println("Error: Balance cannot be negative. Balance remains unchanged.");
            System.out.println("Current Balance: $" + balance);
        }
    }
    public float getBalance()
    {
        return balance;
    }
} 
public class BankAccount {
    public static void main(String[] m)
    {   
        OtherBankAccount a = new OtherBankAccount();
        System.out.println("Account Holder: " + a.getAccountHolder());
        System.out.println("Balance: $" + a.getBalance());

        System.out.println();

        OtherBankAccount b = new OtherBankAccount("Eli", 0.1f);
        System.out.println("Account Holder: " + b.getAccountHolder());
        System.out.println("Balance: $" + b.getBalance());

        b.setBalance(1.0f);
        b.setBalance(-100.0f);
    }
}
