public class BankAccount {
    long  accountNumber;
    String ownerName;
    double balance;

    BankAccount(long accountNumber,String ownerNam){
        this.accountNumber=accountNumber;
        ownerName=ownerNam;
        balance=0;


    }

    public void deposite(long amount){
        if(amount>0){
            balance+=amount;
        }

    }

    public boolean widthdraw(long amount){

        if(amount>0 && amount<=balance){
            balance-=amount;
            return true;
        }
        return false;

    }
    public double getBalance(){
        return balance;
    }
}

