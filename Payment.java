
import java.util.Objects;

public class Order {
    private String orderId;
    private Staff staff;
    private Payment payment;
    private Customer customer;
    private FoodOrder [] foodOrder = new FoodOrder[10];
    private static int totalOrder;
    
    //Consturctor
    public Order(String orderId, FoodOrder[] foodOrder, Staff staff, Payment payment, Customer customer) {
        this.orderId = orderId;
        this.staff = staff;
        this.payment = payment;
        this.customer = customer;
        totalOrder++;
    }
    
    //Non-argument Constructor
    public Order() {
        
    }
    
    public void setOrder(String orderId, FoodOrder[] foodOrder, Staff staff, Payment payment, Customer customer) {
        this.orderId = orderId;
        System.arraycopy(foodOrder,0,this.foodOrder,0,foodOrder.length);
        this.staff = staff;
        this.payment = payment;
        this.customer = customer;
        totalOrder++;
    }
    
    //Getter
    public String getOrderId() {
        return orderId;
    }

    public Staff getStaff() {
        return staff;
    }

    public Payment getPayment() {
        return payment;
    }

    public Customer getCustomer() {
        return customer;
    }


    public static int getTotalOrder() {
        return totalOrder;
    }
    
    public int getFoodOrderNum(){
        return foodOrder.length;
    }

    public FoodOrder[] getFoodOrder() {
        return foodOrder;
    }
    
    
    //Setter
    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public void setStaff(Staff staff) {
        this.staff = staff;
    }

    public void setPayment(Payment payment) {
        this.payment = payment;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

//    public static void setTotalOrder(int totalOrder) {
//        Order.totalOrder = totalOrder;
//    }

    public void setFoodOrder(FoodOrder[] foodOrder) {
        this.foodOrder = foodOrder;
    }
    
    
    public void addFoodOrder(FoodOrder myFoodOrder,int position){
        foodOrder[position] = myFoodOrder;
    }
    
    
    
    //to String
    @Override
    public String toString() {
        String receipt = "";
        
        receipt+=String.format("| %16s%-4s   ","ORDER ID:", orderId) + getPayment().getPayDate() +
                 String.format("       |\n|%8s%s%-19s       |\n|%41s|\n|%34s       |\n|%34s       |\n"," ", "STAFF: ",staff.getName()," ", "QTY  Description       RM  ","---- --------------  ------");
        for (var foodOrder1 : foodOrder) {
            if(foodOrder1 != null){
            receipt+= String.format("|\t%02d %s %-15s %6.2f       |\n", foodOrder1.getQuantity(), " ", foodOrder1.getFood().getFoodType(), foodOrder1.getFood().getPrice() * foodOrder1.getQuantity());
            
            }
            else{
                break;
            }
        }
        receipt+=String.format("|\t===========================       |\n");
        receipt+=String.format("|\tSUBTOTAL:        RM %7.2f       |\n", getPayment().getAmount()) + String.format("|\tTAX(6%%): %17.2f%%       |\n", getPayment().calculateTax()) + String.format("|\tTOTAL :          RM %7.2f       |\n", getPayment().calculateTotal()) + String.format("|%41s|\n|\tPAYMENT ID: %-10s            |", " ",payment.getPayId());

        
            
        return receipt;
    }
    //Hash
    @Override
    public int hashCode() {
        int hash = 5;
        hash = 67 * hash + Objects.hashCode(this.orderId);
        hash = 67 * hash + Objects.hashCode(this.staff);
        hash = 67 * hash + Objects.hashCode(this.payment);
        hash = 67 * hash + Objects.hashCode(this.customer);
        hash = 67 * hash + Objects.hashCode(this.foodOrder);
        return hash;
    }

    //Equals
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final Order other = (Order) obj;
        if (!Objects.equals(this.orderId, other.orderId)) {
            return false;
        }
        if (!Objects.equals(this.staff, other.staff)) {
            return false;
        }
        if (!Objects.equals(this.payment, other.payment)) {
            return false;
        }
        if (!Objects.equals(this.customer, other.customer)) {
            return false;
        }
        return Objects.equals(this.foodOrder, other.foodOrder);
    }
}
