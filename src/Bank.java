import java.util.ArrayList;

public class Bank {
    private String name;
    private ArrayList<Customer> customers = new ArrayList<>(5000);

    public Bank(String name){
        this.name = name;
    }

    private Customer getCustomer(String customerName) {
        for(var customer : customers) {
            if(customer.name().equalsIgnoreCase(customerName)){
                return customer;
            }
        }
        System.out.printf("Customer (%s) was not found %n", customerName);
        return null;
    }

    public void addNewCustomer(String name, double initialDeposit){
        if(getCustomer(name.toUpperCase()) == null){
            Customer customer = new Customer(name, initialDeposit);
            customers.add(customer);
            System.out.println("New customer added: " + customer);
        }
    }

    @Override
    public String toString() {
        return "Bank{" +
                "name='" + name + '\'' +
                ", customers=" + customers +
                '}';
    }

    public void addTransaction(String name, double transactionAmount) {
        Customer customer = getCustomer(name);
        if(customer != null){
            customer.transactions().add(transactionAmount);
        }
    }

    public void printStatement(String name){
        Customer customer = getCustomer(name);
        if(customer == null) {
            return;
        }

        System.out.println("-".repeat(50));
        System.out.printf("%13s: %s %n", "BankName", this.name);
        System.out.printf("%13s: %s %n", "Customer Name",  customer.name());
        System.out.println("Transactions : ");
        for(var amount : customer.transactions()){
            System.out.printf("₹%10.2f (%s)%n", amount, amount<0?"debit" : "credit");
        }
    }
}
