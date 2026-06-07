
import java.util.Objects;

public class Staff extends Person{
    private String staffAddress;
    private double staffSalary;
    private static int totalStaffNum;
    
    //Parameterized Constructor
    //Super Constructor
    public Staff(String personId, String name, String phone, String password, String staffAddress, double staffSalary) {
        super(personId, name, phone, password);
        this.staffAddress = staffAddress;
        this.staffSalary = staffSalary;
        totalStaffNum++;
    }

    //Sub Constructor
    public Staff(String staffAddress, double staffSalary) {
        this.staffAddress = staffAddress;
        this.staffSalary = staffSalary;
        totalStaffNum++;
    }
    
    //Non-argument Constructor
    public Staff(){
       
    }
    
    public void setStaff(String personId, String name, String phone, String password, String staffAddress, double staffSalary) {
        super.setPersonId(personId);
        super.setName(name);
        super.setPhone(phone);
        super.setPassword(password);
        this.staffAddress = staffAddress;
        this.staffSalary = staffSalary;
        totalStaffNum++;
    }
    
    //Getter
    public String getStaffAddress() {
        return staffAddress;
    }

    public double getStaffSalary() {
        return staffSalary;
    }

    public static int getTotalStaffNum() {
        return totalStaffNum;
    }
    
    //Setter
    public void setStaffAddress(String staffAddress) {
        this.staffAddress = staffAddress;
    }

    public void setStaffSalary(double staffSalary) {
        this.staffSalary = staffSalary;
    }
//
//    public static void setTotalStaffNum(int totalStaffNum) {
//        Staff.totalStaffNum = totalStaffNum;
//    }
    
    //To String

    @Override
    public String toString() {
        return super.toString() + String.format("Staff Address: %s \nComission Rate: RM .2f\n", staffAddress, staffSalary);
    }
   
   
    //Hash

    @Override
    public int hashCode() {
        int hash = 7;
        hash = 97 * hash + Objects.hashCode(this.staffAddress);
        hash = 97 * hash + (int) (Double.doubleToLongBits(this.staffSalary) ^ (Double.doubleToLongBits(this.staffSalary) >>> 32));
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
        final Staff other = (Staff) obj;
        if (Double.doubleToLongBits(this.staffSalary) != Double.doubleToLongBits(other.staffSalary)) {
            return false;
        }
        return Objects.equals(this.staffAddress, other.staffAddress);
    }
    
    //Staff log in function
    @Override
    public boolean login(String userId,String password)
    {   
        return userId.equals(getPersonId()) && password.equals(getPassword());
    }
}

 
