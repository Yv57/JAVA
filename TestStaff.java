import java.util.Scanner;
        
public class Test {
    
    public static void main(String[] args) {
          Person[] customerArr = new Customer[10];
        for(int i=0;i<customerArr.length;i++){
            customerArr[i] = new Customer();
        }
        
        Person[] staff = new Staff[10];
        staff[0] = new Staff("S001", "Lim Shao Yang", "010-512-6216", "abcxyz","35, Jalan Junid, Taman Betang, 84000 Muar, Johor.",1234.00);
        staff[1] = new Staff("S002", "Kuek Boon Kang", "010-111-2233", "abcxys","36, Jalan Junid, Taman Betang, 84000 Muar, Johor.",1100.00);
        
        Food[] food = new Food[20];
        food[0] = new Food("F001",7.00,50,"Chicken Wings");
        food[1] = new Food("F002",7.50,20,"Drumstick");
        food[2] = new Food("F003",6.50,25,"Chicken Breast");
        for(int i=Food.getTotalFood();i<food.length;i++){
            food[i] = new Food();
        }
        
        
        FoodOrder[] foodOrder = new FoodOrder[20];
        for(int i=0;i<foodOrder.length;i++){
            foodOrder[i] = new FoodOrder();
        }
//        foodOrder[1] = new FoodOrder(food[1],4);
//        foodOrder[2] = new FoodOrder(food[2],4);
//        foodOrder[3] = new FoodOrder(food[0],4);
//        foodOrder[4] = new FoodOrder(food[1],4);
//        foodOrder[5] = new FoodOrder(food[2],2);
        
        Order[] myOrder = new Order[20];
        for(int i=0;i<myOrder.length;i++){
            myOrder[i] = new Order();
        }
        mainFunction((Customer[])customerArr,(Staff[])staff,food,foodOrder,myOrder);
        
    }
    
    public static void mainFunction(Customer[] customerArr, Staff[] staff, Food[] food, FoodOrder[] foodOrder, Order[] myOrder){
    
        //Polymophism
      
        
        
        while(true){
        int select = mainMenu();
        
        if(select == 1)
        {
           TestStaff.staffLogin(customerArr, staff, food, foodOrder, myOrder);
        }
        
        else if(select == 2)
           {
               TestCustomer.customerMenu(customerArr, staff, food, myOrder, foodOrder);
               
               
           }
       
        else if(select == 3){
            System.out.println("Thank you for using our system!  :)");
            System.exit(0);
        }
         else
        {
           System.out.println("Invalid input, please try again...\n");
        }
       }    
    }


    public static int mainMenu(){
        Scanner scanner = new Scanner(System.in);
        int select = 0;
        
        boolean continueInput;
        do{
            continueInput = true;
           try{ 
                System.out.printf("%11s ______________________________________\n", " ");
                System.out.printf("%11s|%4s  ________          __    __      |\n", " ", " ");
                System.out.printf("%11s|%4s |   __   \\        |  |  /  /     |\n", " ", " ");
                System.out.printf("%11s|%4s |  |  |   |       |  | /  /      |\n", " ", " ");
                System.out.printf("%11s|%4s |  |__|   |  __   |  |/  /       |\n", " ", " ");
                System.out.printf("%11s|%4s |  ______/  |__|  |     {        |\n", " ", " ");
                System.out.printf("%11s|%4s |  |              |  |\\  \\       |\n", " ", " ");
                System.out.printf("%11s|%4s |  |              |  | \\  \\      |\n", " ", " ");
                System.out.printf("%11s|%4s |__|              |__|  \\__\\     |\n", " ", " ");
                System.out.printf("%11s|______________________________________|\n", " ");
        
                System.out.printf("\n\n");
                System.out.printf("%4s<Welcome to Parrot K restaurant Point-Of-Sales System>\n\n", " ");
   
                System.out.println("1. Staff");
                System.out.println("2. Customer");
                System.out.println("3. Exit");
                System.out.print("Enter your selection: ");
                select = scanner.nextInt();
                
                continueInput = false;
           }
           catch(Exception ex){
               System.out.println("Invalid input, an integer is required...\n");
               scanner.nextLine();
           }
        }while(continueInput);
        
        return select;
    }
}
