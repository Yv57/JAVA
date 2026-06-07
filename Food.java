
public class Customer extends Person{
    
    private static int totalCustNum = 0;
    private double accBalance;
    
    //Parameterized Consturctor
    public Customer(String personId, String name, String phone,String password,double accBalance) {
        super(personId, name, phone,password);
        this.accBalance = accBalance;
        totalCustNum ++;
        
    }

    //Non-argument Contructor
    public Customer() {
       
    }
    
    public void setCustomer(String personId, String name, String phone,String password,double accBalance){
        super.setPersonId(personId);
        super.setName(name);
        super.setPhone(phone);
        super.setPassword(password);
        this.accBalance = accBalance;
        totalCustNum++;
    }
    
    //Getter
  
    public static int getTotalCustNum() {
        return totalCustNum;
    }

    public double getAccBalance() {
        return accBalance;
    }
    
    
    
    //Setter
//    public static void setTotalCustNum(int totalCustNum) {
//        Customer.totalCustNum = totalCustNum;
//    }

    public void setAccBalance(double accBalance) {
        this.accBalance = accBalance;
    }
    

    @Override
    public String toString() {
        return super.toString()+String.format("Account Balance: RM %.2f\n", accBalance);
    }
    
    @Override    
    public boolean equals(Object o) 
    {
        return o instanceof Customer;
    }

    @Override
    public int hashCode() {
        int hash = 3;
        hash = 67 * hash + (int) (Double.doubleToLongBits(this.accBalance) ^ (Double.doubleToLongBits(this.accBalance) >>> 32));
        return hash;
    }
    
    @Override
    public boolean login(String userId,String password){
        return userId.equals(super.getPersonId()) && password.equals(super.getPassword());
    }
    
    

    

    
    
    
}
