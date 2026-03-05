
public class BasicAccount extends Account {

    BasicAccount(int b){
        super(b);
    }
    
    @Override
    public String accountType(){
        return "BasicAccount";
    }

    @Override
    public void withdraw(int amount){

        if(amount > getBalance() || amount<0 ){
            throw new ATMException("Insufficiet balance");
        }

        else{
            setBalance(getBalance() - amount);
            System.out.printf("Withdrawal succesfull New balance: %d \n", getBalance());
        }
    }

    @Override
    public void deposit(int amount){
        
        if(amount < 0){
            throw new ATMException("Insufficiet deposit");
        }

        else{
            setBalance(getBalance() + amount);
            System.out.printf("Deposit succesfull New balance: %d \n", getBalance());
        }
    }
}
