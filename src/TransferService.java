public class TransferService {
    public static boolean transfer(BankAccount sender, BankAccount receiver, double amount) {
    if (amount <= 0) {
        System.out.println("Enter a valid transfer amount.");
        return false;
    }

    if (sender == receiver) {
        System.out.println("You cannot transfer money to the same account.");
        return false;
    }

    if (amount > sender.getBalance()) {
        System.out.println("Insufficient funds.");
        return false;
    }
    if(sender.withdraw(amount)) {

       if(receiver.deposit(amount)) {
        //    System.out.println("Transfer successful. Your available balance is £" + sender.getBalance());
           return true;
       }else {
           // If deposit fails, refund the sender
           sender.deposit(amount);
        //    System.out.println("Transfer failed. Your available balance is £" + sender.getBalance());
           return false;
       }
    }
    return false;
}

}
