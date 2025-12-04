
import java.util.ArrayList;

public class Customer {
    private String name, email;
    ArrayList<Double> purchaseHistory = new ArrayList<>();
    protected double totalPurchases = 0;

    public Customer(String _name,String _email) {
        this.name=_name;
        this.email=_email;
    }

    public void addPurchase(double _amount){
        if(_amount > 0) this.purchaseHistory.add(_amount);
        else System.out.println("Please enter valid number!");
    }

    public double calculateTotalExpenditure(){
        purchaseHistory.forEach(element -> this.totalPurchases += element);
        return this.totalPurchases;
    }

    public void displayCustomerInfo(){
        System.out.println("Customer Name: "+this.name);
        System.out.println("Customer Email: "+this.email);
    }
}
