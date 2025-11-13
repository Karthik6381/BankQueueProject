import java.util.LinkedList;
import java.util.Scanner;

class Customer {
    String name;
    int accountNumber;
    String serviceType;

    Customer(String name, int accountNumber, String serviceType) {
        this.name = name;
        this.accountNumber = accountNumber;
        this.serviceType = serviceType;
    }

    @Override
    public String toString() {
        return "Customer{" +
                "Name='" + name + '\'' +
                ", Account No=" + accountNumber +
                ", Service='" + serviceType + '\'' +
                '}';
    }
}

public class BankQueue {
    LinkedList<Customer> queue = new LinkedList<>();

    public void addCustomer(Customer c) {
        queue.addLast(c);
        System.out.println(c.name + " added to the queue.");
    }

    public void serveCustomer() {
        if (queue.isEmpty()) {
            System.out.println("No customers in queue!");
        } else {
            Customer served = queue.removeFirst();
            System.out.println("Serving: " + served.name);
        }
    }

    public void displayQueue() {
        if (queue.isEmpty()) {
            System.out.println("Queue is empty.");
        } else {
            System.out.println("Current Queue:");
            for (Customer c : queue) {
                System.out.println(c);
            }
        }
    }

    public void showSize() {
        System.out.println("Total customers waiting: " + queue.size());
    }

    public static void main(String[] args) {
        BankQueue bankQueue = new BankQueue();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- Bank Queue System ---");
            System.out.println("1. Add Customer");
            System.out.println("2. Serve Customer");
            System.out.println("3. Display Queue");
            System.out.println("4. Show Queue Size");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");
            int choice = sc.nextInt();
            sc.nextLine(); // Consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter Customer Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Account Number: ");
                    int accNo = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Service Type (Deposit/Withdraw/etc.): ");
                    String service = sc.nextLine();
                    bankQueue.addCustomer(new Customer(name, accNo, service));
                    break;

                case 2:
                    bankQueue.serveCustomer();
                    break;

                case 3:
                    bankQueue.displayQueue();
                    break;

                case 4:
                    bankQueue.showSize();
                    break;

                case 5:
                    System.out.println("Exiting... Have a nice day!");
                    System.exit(0);

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
