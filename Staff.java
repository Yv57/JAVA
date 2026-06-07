
import java.util.Objects;


public abstract class Person {
    private String personId;
    private String name;
    private String phone;
    private String password;

    //Parameterized Contructor
    protected Person(String personId, String name, String phone, String password) {
        this.personId = personId;
        this.name = name;
        this.phone = phone;
        this.password = password;
    }
    
    //Non-argument Constructor
    protected Person(){
        
    }
  
    
    //Getter
    public String getPersonId() {
        return personId;
    }

    public String getName() {
        return name;
    }

    public String getPhone() {
        return phone;
    }
    
    public String getPassword(){
        return password;
    }
    
    //Setter
    public void setPersonId(String personId) {
        this.personId = personId;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }
    
    public void setPassword(String password){
        this.password = password;
    }

    @Override
    public String toString() {
        return String.format("Person ID      : %s\nName           : %s\nPhone number   : %s\nPassword       : %s\n", personId, name, phone, password);
    }

    
    
    @Override
    public int hashCode() {
        int hash = 3;
        hash = 19 * hash + Objects.hashCode(this.personId);
        hash = 19 * hash + Objects.hashCode(this.name);
        hash = 19 * hash + Objects.hashCode(this.phone);
        hash = 19 * hash + Objects.hashCode(this.password);
        return hash;
    }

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
        final Person other = (Person) obj;
        if (!Objects.equals(this.personId, other.personId)) {
            return false;
        }
        if (!Objects.equals(this.name, other.name)) {
            return false;
        }
        if (!Objects.equals(this.phone, other.phone)) {
            return false;
        }
        return Objects.equals(this.password, other.password);
    }
    
    
    /* Abstract method login */
    public abstract boolean login(String personId,String password);

    
}
