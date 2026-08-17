package StaticNonStaticMethods;

public class BankAccount {
    String accountHolder;
    double balance;

    public void deposite(double amount){
        balance+=amount;
    }

    public void widthdraw(double amount){
        if(balance>=amount){
            balance-=amount;
        }else{
            System.out.println("Insufficient Balance");
        }
    }

    public void transfer(BankAccount receiver,double amount){
        if(balance>=amount){
            widthdraw(amount);
            receiver.deposite(amount);
            System.out.println("Transfer Successfully");
        }else{
            System.out.println("Insufficient Balance");
        }
    }

    public void displayBalance(){
        System.out.println("Account holder: "+accountHolder);
        System.out.println("Balance: "+balance);
    }

    public static void main(String[] args){
        BankAccount b1=new BankAccount();
        b1.accountHolder="Shreya";
        b1.balance=567890.89;
        b1.deposite(50000);

        BankAccount b2=new BankAccount();
        b2.accountHolder="Sarthak";
        b2.deposite(1000);


        System.out.println("Bdefore Transfer");
        b1.displayBalance();
        b2.displayBalance();

        b1.transfer(b2,500);
        System.out.println("After Transfer");
        b2.displayBalance();
    }
    
}
