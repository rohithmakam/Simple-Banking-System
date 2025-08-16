public class Main {
    public static void main(String[] args) {


        Bank bank = new Bank("SBI");
        bank.addNewCustomer("Rohith", 5000);
        System.out.println(bank);

        bank.addTransaction("rohith",-300);
        bank.addTransaction("rohith",-2000);
        bank.printStatement("rohith");
    }

}
