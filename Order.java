
import java.util.Objects;

public class FoodOrder {
    private Food food;
    private int quantity;
    private static int totalFoodOrder = 0;
    
    //Parameterized Contructor
    public FoodOrder(Food food,int quantity) {
        this.food = food;
        this.quantity = quantity;
        totalFoodOrder += 1;
    }
    
    //Non-argumented Contructor
    public FoodOrder(){
        
    }
    
    public void setFoodOrder(Food food,int quantity) {
        this.food = food;
        this.quantity = quantity;
        totalFoodOrder += 1;
    }
    
    //Getter

    public Food getFood() {
        return food;
    }
    
    public int getQuantity(){
        return quantity;
    }

    public static int getTotalFoodOrder() {
        return totalFoodOrder;
    }
    
    
    
    //Setter
    public void setFood(Food food) {
        this.food = food;
    }
    
    public void setQuantity(int quantity){
        this.quantity = quantity;
    }

//    public static void setTotalFoodOrder(int totalFoodOrder) {
//        FoodOrder.totalFoodOrder = totalFoodOrder;
//    }
    
    
    
    //To String method
    @Override
    public String toString() {
        return String.format("%-21s%5sRM %.2f%5s%10d",food.getFoodType(), " ",food.getPrice()," ",quantity);
    }
    
    //Hash
    @Override
    public int hashCode() {
        int hash = 7;
        hash = 83 * hash + Objects.hashCode(this.quantity);
        hash = 83 * hash + Objects.hashCode(this.food);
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
        final FoodOrder other = (FoodOrder) obj;
        if (!Objects.equals(this.quantity, other.quantity)) {
            return false;
        }
        return Objects.equals(this.food, other.food);
    }
}
