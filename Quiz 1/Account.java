

public abstract class Account implements ATMOperations {
    private int balance;

    Account(int b){
        balance=b;
    }

    @Override
    public int getBalance(){
        return balance;
    }

    public void setBalance(int amount){
        balance= amount;
    }

    public void deposit(){

    }

    public void withdraw(){

    }

    public abstract String accountType();
}
