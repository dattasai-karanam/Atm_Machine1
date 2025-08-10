import java.util.Scanner;
public class atm {
    double Balance;
    int pin=2005;
    //  A Function To Create A pin
    public void checkpin(){
        System.out.println("Enter a valid pin :");
        Scanner Sc=new Scanner(System.in);
        int Enterpin=Sc.nextInt();
        if(pin==Enterpin){
            System.out.println("Succesfully Entered a valid pin");
            menu();
        }
        else{
            checkpin();
        }
    }
// A function To create A menu
    public void menu() {
        System.out.println("welcome to Menu");
        System.out.println("1.Account Balance");
        System.out.println("2.Deposit Money");
        System.out.println("3.Cash Withdrawl");
        System.out.println("4.Exit");
        Scanner Sc = new Scanner(System.in);
        int num = Sc.nextInt();
        switch(num) {
            case 1:
                AccountBalance();

            case 2:
                DepositMoney();

            case 3:
                CashWithdrawl();

            case 4:
                Exit();
            default:System.out.println("enter a valid choice");
                menu();
        }
//        if (num == 1) {
//            AccountBalance();
//        } else if (num == 2) {
//            DepositMoney();
//        } else if (num == 3) {
//            CashWithdrawl();
//        } else if (num == 4) {
//            Exit();
//
//        } else {
//            System.out.println("enter a valid choice ");
//        }

    }




    public void AccountBalance(){
        System.out.println("Account Balance is "+Balance);
        menu();
    }

    public void DepositMoney(){
        System.out.println(" Enter the Amount to Deposit Money :");
        int Amount;
        Scanner Sc=new Scanner(System.in);
        Amount=Sc.nextInt();
        Balance=Balance+Amount;
        System.out.println(" Sucessfully Deposited Amount in your Account Balance is "+Balance);
   menu();
    }
    public void CashWithdrawl() {
        System.out.println(" Enter the Amount to cash Withdrawl  :");
        int Amount;
        Scanner Sc = new Scanner(System.in);
        Amount = Sc.nextInt();
        if(Amount>Balance) {
            System.out.println("Insufficient Funds \n");
        }
        else{
            Balance = Balance - Amount;
            System.out.println(" Sucessfully Cash is Withdrawl in your Account Balance is " + Balance);
        }
        menu();
    }
    public void Exit(){
        Balance=0;
        checkpin();
    }


    public static void main(String[]args){
        atm ref=new atm();
        ref.checkpin();

    }
}

