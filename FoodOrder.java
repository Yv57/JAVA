
import java.util.Objects;

public class Food {
    private String foodId;
    private double price;
    private int quantity;
    private String foodType;
    private static int totalFood;

    //Parameterizd Contructor
    public Food(String foodId, double price, int quantity, String foodType) {
        this.foodId = foodId;
        this.price = price;
        this.quantity = quantity;
        this.foodType = foodType;     
        totalFood++;
    }
    
    //Non-argumented Contructor
    public Food(){
        
    }
    
    public void setFood(String foodId, double price, int quantity, String foodType) {
        this.foodId = foodId;
        this.price = price;
        this.quantity = quantity;
        this.foodType = foodType;     
        totalFood++;
    }

    //Getter
    public String getFoodId() {
        return foodId;
    }

    public double getPrice() {
        return price;
    }
    
    public int getQuantity(){
        return quantity;
    }

    public String getFoodType() {
        return foodType;
    }

    public static int getTotalFood() {
        return totalFood;
    }
    
    //Setter
    public void setFoodId(String foodId) {
        this.foodId = foodId;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void setQuantity(int quantity){
        this.quantity = quantity;
    }
    
    public void setFoodType(String foodType) {
        this.foodType = foodType;
    }

    public static void setTotalFood(int totalFood) {
        Food.totalFood = totalFood;
    }
    
    // To String method
    @Override
    public String toString(){
        return String.format("%-10s%-5s%-20s%-5s%-10d%-5sRM %-10.2f\n",foodId," ",foodType," ",quantity," ",price);
    }

    //Hash

    @Override
    public int hashCode() {
        int hash = 5;
        hash = 19 * hash + Objects.hashCode(this.foodId);
        hash = 19 * hash + (int) (Double.doubleToLongBits(this.price) ^ (Double.doubleToLongBits(this.price) >>> 32));
        hash = 19 * hash + this.quantity;
        hash = 19 * hash + Objects.hashCode(this.foodType);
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
        final Food other = (Food) obj;
        if (Double.doubleToLongBits(this.price) != Double.doubleToLongBits(other.price)) {
            return false;
        }
        if (this.quantity != other.quantity) {
            return false;
        }
        if (!Objects.equals(this.foodId, other.foodId)) {
            return false;
        }
        return Objects.equals(this.foodType, other.foodType);
    }
    
    
}

