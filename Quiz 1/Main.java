import java.util.Scanner;

public class Main{
    public static void main(String args[]){
        ATMOperations acc = new BasicAccount(1000);
        int choice;
        int password;
        Scanner input= new Scanner(System.in);

        password = input.nextInt();

        if(password == 1234){

            try {
            
                while(true) { 
                    System.out.printf("1) Check Balance \n");
                    System.out.printf("2) Deposit \n");
                    System.out.printf("3) Withdraw \n");
                    System.out.printf("4) Exit \n");
                    choice = input.nextInt();

                    if(choice ==1 ){
                        System.out.printf("Balance: %d \n", acc.getBalance());
                    }

                    else if(choice ==2 ){
                        int amount;
                        amount = input.nextInt();
                        acc.deposit(amount);
                    }

                    else if(choice ==3 ){
                        int amount;
                        amount = input.nextInt();
                        acc.withdraw(amount);
                    }

                    else if(choice == 4){
                        break;
                    }

                    else{
                        System.out.println("Incorrect choice.");
                    }
                } 
                
            } 

            catch (Exception e) {
                System.out.printf("Exception: %s", e.getMessage());
            }
        }

        else{
            System.out.println("Incorrect PIN.");
            System.out.println("Program terminated.");
        }

        
    }
}
