public class index {
    public static void main(String[] args) {
        Question_02();
    }

    public static void Question_01() {
        Customer custom_01 = new Customer("Ali", "ali@google.com");
        custom_01.addPurchase(-1);
        custom_01.addPurchase(0);
        custom_01.addPurchase(100);
        custom_01.displayCustomerInfo();
        System.out.println("Total purchase is: "+ custom_01.calculateTotalExpenditure());

        Customer custom_02 = new Customer("Ahmed", "ahmed@google.com");
        custom_02.addPurchase(-9);
        custom_02.addPurchase(0);
        custom_02.addPurchase(950);
        custom_02.displayCustomerInfo();
        System.out.println("Total purchase is: "+ custom_02.calculateTotalExpenditure());
    }

    public static void Question_02() {
        BankAccount acc_01 = new BankAccount("A01", "Ali");
        acc_01.deposit(0);
        acc_01.deposit(10);
        acc_01.deposit(100);
        acc_01.deposit(1000);
        acc_01.deposit(10000);
        acc_01.deposit(100000);
        acc_01.deposit(20);
        acc_01.displayAccountSummary();

        System.out.println();

        BankAccount acc_02 = new BankAccount("B02", "Ahmed");
        acc_02.deposit(-10);
        acc_02.deposit(0);
        acc_02.deposit(120);
        acc_02.deposit(1200);
        acc_02.deposit(1250);
        acc_02.deposit(12020);
        acc_02.deposit(120030);
        acc_02.deposit(95);
        acc_02.displayAccountSummary();
    }
}
