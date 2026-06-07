
import java.time.LocalDate;
import java.util.Objects;

public class Payment {
    private String payId;
    private double amount;
    private LocalDate payDate; 
    private static double taxRate = 0.06;

    //Parameterized Contructor
    public Payment(String payId, double amount, LocalDate payDate) {
        this.payId = payId;
        this.amount = amount;
        this.payDate = payDate;
    }
    
    public Payment(String payId,double amount){
        this.payId = payId;
        this.amount = amount;
    }
    
    //Non-argumented Constructor
    public Payment(){
        
    }
    
    //Getter
    public String getPayId() {
        return payId;
    }

    public double getAmount() {
        return amount;
    }

    public LocalDate getPayDate() {
        return payDate;
    }
    
    //Setter
    public void setPayId(String payId) {
        this.payId = payId;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }
    
    public double calculateTax(){
        return amount * taxRate;
    }
    
    public double calculateTotal(){
        return amount + calculateTax();
    }
    
    //To String
    @Override
    public String toString() {
        return String.format("%-12s  %-10s  %17.2f\n", payDate, payId, calculateTotal());
    }

    //Hash
    @Override
    public int hashCode() {
        int hash = 3;
        hash = 19 * hash + Objects.hashCode(this.payId);
        hash = 19 * hash + (int) (Double.doubleToLongBits(this.amount) ^ (Double.doubleToLongBits(this.amount) >>> 32));
        hash = 19 * hash + Objects.hashCode(this.payDate);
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
        final Payment other = (Payment) obj;
        if (Double.doubleToLongBits(this.amount) != Double.doubleToLongBits(other.amount)) {
            return false;
        }
        if (!Objects.equals(this.payId, other.payId)) {
            return false;
        }
        return Objects.equals(this.payDate, other.payDate);
    }
}
