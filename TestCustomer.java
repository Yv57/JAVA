
import java.util.Scanner;
import java.time.LocalDate;

public class TestStaff {
    public static void staffLogin(Customer[] customerArr, Staff[] staff, Food[] food, FoodOrder[] foodOrder, Order[] order){
        Scanner scanner = new Scanner(System.in);
        int count = 0;
           
        System.out.println("\nStaff Login Page");
               System.out.println("================");
           while(true){
               boolean getId = false;
               
               System.out.print("Enter your staff ID('x' to stop): ");
               String userId = scanner.nextLine();
               if("x".equals(userId.toLowerCase())){
                   break;
               }
                for(int i=0;i<staff.length;i++){
                    if(staff[i]!=null){
                    if(staff[i].getPersonId().equals(userId)){
                        while(true){
                            System.out.print("Enter your password: ");
                            String userPassword = scanner.nextLine().trim();
                            if (staff[i].login(userId, userPassword) == true) {
                                System.out.println("\nWelcome " + staff[i].getName() + "!\n");
                                staffMenu(customerArr, staff, food, foodOrder, order);
                            } else {
                                System.out.println("Wrong password, please try again...");
                                count++;
                            }
                            if(count == 3){
                                System.out.println("\nYou have you have entered the wrong password more than 3 times, please try later...");
                                break;
                            } 
                        }
                        getId = true;
                        break;
                    }
                    }
                }       
                if(getId){
                    break;
                }
                else{
                    System.out.println("Wrong staff ID, please try again...");
                }
            }
    }
    
    public static void staffMenu(Customer[] customerArr, Staff[] staff, Food[] food, FoodOrder[] foodOrder, Order[] order){
        Scanner scanner = new Scanner(System.in);
        boolean continueInput = true;
        
        while(true){
            do{
                try{
                    System.out.println("Staff Main Page");
                    System.out.println("===============");
                    System.out.println("1. Check Customer Order");
                    System.out.println("2. Display Food Information");
                    System.out.println("3. Update Food Information");
                    System.out.println("4. Add New Food Information");
                    System.out.println("5. Delete Food Information");
                    System.out.println("6. Display Transaction History");
                    System.out.println("7. Generate Daily Report");
                    System.out.println("8. Back to Main Menu");
                    System.out.print("Please enter your selection: ");
                    int select = scanner.nextInt();
               
                    
                    switch (select) {
                        case 1: checkOrder(foodOrder); break;
                        case 2: displayFoodInfo(food); break;
                        case 3: updateFoodInfo(food); break;
                        case 4: addNewFood(food); break;
                        case 5: deleteFoodInfo(food); break;
                        case 6: displayTransaction(order); break;
                        case 7: dailyReport(food, foodOrder); break;
                        case 8: Test.mainFunction(customerArr,staff,food,foodOrder, order);break;
                        default: System.out.println("\nInvalid input, please enter again...\n");
                    }
          
                    continueInput = false;
                }
                catch(Exception ex){
                        System.out.println("Invalid input, an integer is required...\n");
                        scanner.nextLine();
                } 
            }while(continueInput);
        }
    }
     
    public static void checkOrder(FoodOrder[] foodOrder){
        LocalDate dateObj = LocalDate.now();
         
        int countOrder = 0;
        
        System.out.printf("\n%17sFood Order List  Date: ", " ");
        System.out.println(dateObj);
        System.out.printf("%17s===============\n", " ");
                
        System.out.printf("%-20s%5s%-10s%5s%s\n", "   Food Type"," ", "  Price", " ",  " Quantity");
        System.out.printf("%-20s%5s%-10s%5s%s\n", "----------------"," ", "---------"," ", "----------");
        
        for(int i=0;i<FoodOrder.getTotalFoodOrder();i++){
            if(foodOrder[i].getFood().getFoodId() != null){
                System.out.println(foodOrder[i].toString());
                countOrder++;
            }
        }
        System.out.printf("%-20s%5s%-10s%5s%s\n", "----------------"," ", "---------"," ", "----------");
        System.out.println("\n<" + countOrder + " food order record(s) listed>\n\n");
    }
    
    public static void displayFoodInfo(Food[] food){
        LocalDate dateObj = LocalDate.now();
        
        System.out.printf("\n%22sFood Information        Date: ", " ");
        System.out.println(dateObj);
        System.out.printf("%22s================\n", " ");
        System.out.printf("%-10s%-5s%-20s%-5s%-10s%-5s%-10s\n", "Food ID"," ", "   Food Type"," ", "Quantity"," ", " Price");
        System.out.printf("%-10s%-5s%-20s%-5s%-10s%-5s%-10s\n", "-------"," ", "----------------"," ", "--------"," ", "-------");
        
        int foodRecord = 0;
        
        for(int i=0;i<Food.getTotalFood();i++){
            if(food[i].getFoodId()!= null){
                System.out.print(food[i].toString());
                foodRecord++;
            }
        }
        System.out.printf("%-10s%-5s%-20s%-5s%-10s%-5s%-10s\n", "-------"," ", "----------------"," ", "--------"," ", "-------");
        System.out.println("\n<" + foodRecord + " food record(s) listed>\n\n");
    }
    
    public static void updateFoodInfo(Food[] food){
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("\n\nUpdate Food Information");
        System.out.println("=======================");
        int modifiedRecord = 0;
        
        OUTER:
        while(true){
            System.out.print("Enter the food ID of food need to be modified: ");
            String inputId = scanner.next();
        
            boolean getId = false;
        
            for(int i=0;i<food.length;i++){
                if(food[i].getFoodId() != null){
                  if(inputId.equals(food[i].getFoodId())){
                    getId = true;
                    System.out.printf("\n%25sSearched Result\n"," ");
                    System.out.printf("%25s===============\n"," ");
                    System.out.printf("%-10s%-5s%-20s%-5s%-10s%-5s%-10s\n", "Food ID"," ", "   Food Type"," ", "Quantity"," ", " Price");
                    System.out.printf("%-10s%-5s%-20s%-5s%-10s%-5s%-10s\n", "-------"," ", "----------------"," ", "--------"," ", "-------");
                    System.out.println(food[i].toString());
                
                    boolean continueInput = true;
                    do{
                        try{
                            System.out.println("1. Modify Food Type");
                            System.out.println("2. Modify Quantity");
                            System.out.println("3. Modify Price");
                            System.out.println("4. Modify All");
                            System.out.print("Enter you selection: ");
                            int select = scanner.nextInt();
                            food[i] = modifyFood(food[i],select);
                            
                            modifiedRecord++;   
                           
                            System.out.printf("\n%25sUpdated Result\n"," ");
                            System.out.printf("%24s================\n"," ");
                            System.out.printf("%-10s%-5s%-20s%-5s%-10s%-5s%-10s\n", "Food ID"," ", "   Food Type"," ", "Quantity"," ", " Price");
                            System.out.printf("%-10s%-5s%-20s%-5s%-10s%-5s%-10s\n", "-------"," ", "----------------"," ", "--------"," ", "-------");
                            System.out.println(food[i].toString());
                            
                            continueInput = false;
                        }
                        catch(Exception ex){
                            System.out.println("Invalid input, an integer is required...\n");
                            scanner.nextLine();
                        }
                    }while(continueInput);
                
                    char yesNo;
                    do{
                        System.out.print("\nDo you want to modify another food record?(Y/N): ");
                        yesNo = Character.toLowerCase(scanner.next().charAt(0));
            
                        if(yesNo == 'y'){
                            scanner.nextLine();
                        }   
                        else if(yesNo == 'n'){
                            System.out.println("\n<" + modifiedRecord + " food record(s) updated>\n"); 
                            break OUTER;
                        }   
                        else{
                            System.out.println("Invalid input, please try again...\n");
                        }
                    }while(yesNo != 'y' && yesNo != 'n');
                    break;
                  }
                }
                else{
                    break;
                }
            }
            
            if(!getId){
                System.out.println("Invalid input, please try again...");
            }
        }
    }
    
    public static Food modifyFood(Food food,int select){
        Scanner scanner = new Scanner(System.in);
        
        switch(select){
            case 1: 
                boolean valid;
                do{
                    valid = true;
                    System.out.print("Enter food name: ");
                    food.setFoodType(scanner.nextLine());
                       
                    if(!food.getFoodType().matches("[a-zA-Z ]+")){
                        System.out.println("Invalid input, cannot include input other than alphabet and blank space...");
                        valid = false;
                    }                       
                }while(!valid);
                break;
            case 2:
                food.setQuantity(-1);
                    do{   
                        try{ 
                            System.out.print("Enter quantity available: ");
                            food.setQuantity(scanner.nextInt());
                            if(food.getQuantity() <= 0){
                                System.out.println("Invalid input, please try again...");
                            }
                        }
                        catch(Exception ex){
                             System.out.println("Invalid input, an integer is required...");
                             scanner.nextLine();
                        }
                    }while(food.getQuantity() <= 0);
                    break;
            case 3:
                food.setPrice(-1.0);
                    do{   
                        try{ 
                            System.out.print("Enter price: ");
                            food.setPrice(scanner.nextDouble());
                            if(food.getPrice() <= 0){
                                System.out.println("Invalid input, please try again...");
                            }
                        }
                        catch(Exception ex){
                             System.out.println("Invalid input, an number is required...");
                             scanner.nextLine();
                        }
                    }while(food.getPrice() <= 0);
                    break;
            case 4:
                do{
                    valid = true;
                    System.out.print("Enter food name: ");
                    food.setFoodType(scanner.nextLine());
                       
                    if(!food.getFoodType().matches("[a-zA-Z ]+")){
                        System.out.println("Invalid input, cannot include input other than alphabet and blank space...");
                        valid = false;
                    }                       
                }while(!valid);
                
                
                    food.setQuantity(-1);
                    do{   
                        try{ 
                            System.out.print("Enter quantity available: ");
                            food.setQuantity(scanner.nextInt());
                            if(food.getQuantity() <= 0){
                                System.out.println("Invalid input, please try again...");
                            }
                        }
                        catch(Exception ex){
                             System.out.println("Invalid input, an integer is required...");
                             scanner.nextLine();
                        }
                    }while(food.getQuantity() <= 0);
                    
                    food.setPrice(-1.0);
                     do{   
                        try{ 
                            System.out.print("Enter price: ");
                            food.setPrice(scanner.nextDouble());
                            if(food.getPrice() <= 0){
                                System.out.println("Invalid input, please try again...");
                            }
                        }
                        catch(Exception ex){
                             System.out.println("Invalid input, an number is required...");
                             scanner.nextLine();
                        }
                    }while(food.getPrice() <= 0);
                    break;
            default:
                System.out.println("Invalid input, please try again...");
        }
        
        return food;
    }
    
    public static void addNewFood(Food[] food){
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("\nAdd New Food Information");
        System.out.println("========================");
        int newRecord = 0;
        OUTER:
        while(true){
            for(int i=0;i<food.length;i++){
                if(food[i].getFoodId()==null){
                    String foodName;
                    boolean valid;
                    do{
                        valid = true;
                        System.out.print("Enter food name: ");
                        foodName = scanner.nextLine();
                       
                            if(!foodName.matches("[a-zA-Z ]+")){
                                System.out.println("Invalid input, cannot include input other than alphabet and blank space...");
                                valid = false;
                            }                       
                    }while(!valid);
                    
                    int quantity = -1;
                    do{   
                        try{ 
                            System.out.print("Enter quantity available: ");
                            quantity = scanner.nextInt();
                            if(quantity <= 0){
                                System.out.println("Invalid input, please try again...");
                            }
                        }
                        catch(Exception ex){
                             System.out.println("Invalid input, an integer is required...");
                             scanner.nextLine();
                        }
                    }while(quantity <= 0);
                    
                    double price = -1.0;
                    do{   
                        try{ 
                            System.out.print("Enter price: ");
                            price = scanner.nextDouble();
                            if(price <= 0){
                                System.out.println("Invalid input, please try again...");
                            }
                        }
                        catch(Exception ex){
                             System.out.println("Invalid input, an number is required...");
                             scanner.nextLine();
                        }
                    }while(price <= 0);
            
//                    food[i].setFoodId("F00"+(i+1));
//                    food[i].setPrice(price);
//                    food[i].setQuantity(quantity);
//                    food[i].setFoodType(foodName);
                    food[i].setFood("F00"+(i+1), price, quantity, foodName);
                    newRecord++;
                    break;
                }
            }
            
            char yesNo;
            do{
                System.out.print("Do you want to add new food?(Y/N): ");
                yesNo = Character.toLowerCase(scanner.next().charAt(0));
            
                if(yesNo == 'y'){
                    scanner.nextLine();
                }   
                else if(yesNo == 'n'){
                        System.out.println("\n<" + newRecord + " food record(s) created>\n"); 
                        break OUTER;
                }   
                else{
                    System.out.println("Invalid input, please try again...\n");
                }
            }while(yesNo != 'y' && yesNo != 'n');
        }
    }
    
    public static void deleteFoodInfo(Food[] food){
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("\n\nDelete Food Information");
        System.out.println("=======================");
        int deletedRecord = 0;
        
        OUTER:
        while(true){
            System.out.print("Enter the food ID of food need to be deleted: ");
            String inputId = scanner.next();
        
            boolean getId = false;
        
            int i;
            for(i=0;i<Food.getTotalFood();i++){
                if(food[i].getFoodId() != null){
                  if(inputId.equals(food[i].getFoodId())){
                    getId = true;
                    System.out.printf("\n%25sSearched Result\n"," ");
                    System.out.printf("%25s===============\n"," ");
                    System.out.printf("%-10s%-5s%-20s%-5s%-10s%-5s%-10s\n", "Food ID"," ", "   Food Type"," ", "Quantity"," ", " Price");
                    System.out.printf("%-10s%-5s%-20s%-5s%-10s%-5s%-10s\n", "-------"," ", "----------------"," ", "--------"," ", "-------");
                    System.out.println(food[i].toString());
                              
                    char yesNo;
                    do{
                        System.out.print("\nDo you want to delete this food record?(Y/N): ");
                        yesNo = Character.toLowerCase(scanner.next().charAt(0));
            
                        if(yesNo == 'y'){
                            for(int x=i; x<Food.getTotalFood(); x++){
                                if(x == (Food.getTotalFood() - 1)){
                                    food[x].setFoodId(null);
                                    food[x].setFoodType(null);
                                    food[x].setPrice(0);
                                    food[x].setQuantity(0);
                                }
                                else{
                                    food[x].setFoodType(food[x+1].getFoodType());
                                    food[x].setPrice(food[x+1].getPrice());
                                    food[x].setQuantity(food[x+1].getQuantity());
                                }
                            }
                            Food.setTotalFood(Food.getTotalFood() - 1);
                            System.out.println("Record deleted!");
                            deletedRecord++;
                        }    
                        else if(yesNo != 'n'){
                            System.out.println("Invalid input, please try again...\n");
                        }
                    }while(yesNo != 'y' && yesNo != 'n');
                    
                    
                    do{
                        System.out.print("\nDo you want to delete another food record?(Y/N): ");
                        yesNo = Character.toLowerCase(scanner.next().charAt(0));
            
                        if(yesNo == 'y'){
                            scanner.nextLine();
                        }   
                        else if(yesNo == 'n'){
                            System.out.println("\n<" + deletedRecord + " food record(s) deleted>\n"); 
                            break OUTER;
                        }   
                        else{
                            System.out.println("Invalid input, please try again...\n");
                        }
                    }while(yesNo != 'y' && yesNo != 'n');
                    break;
                  }
                }
                else{
                    break;
                }
            }
            
            if(!getId){
                System.out.println("Invalid input, please try again...");
            }
        }
    }
    
    public static void displayTransaction(Order[] order){
        int countOrder = 0;
        
        System.out.printf("%12sTransaction History\n", " ");
        System.out.printf("%12s===================\n", " ");
        System.out.printf("%12s  %10s  %17s\n", "Payment Date", "Payment ID", "Total Payment(RM)");
        System.out.printf("%12s  %10s  %17s\n", "------------", "----------", "-----------------");
        for(int i=0;i<Order.getTotalOrder();i++){
                System.out.print(order[i].getPayment().toString());
                countOrder++;
            
        }
        System.out.printf("%12s  %10s  %17s\n", "------------", "----------", "-----------------");
        System.out.println("\n<" + countOrder + " transaction(s) listed>\n\n");
        
    }
    
    public static void dailyReport(Food[] food, FoodOrder[] foodOrder){
        LocalDate dateObj = LocalDate.now();
        Food[] totalFood = new Food[20];
        int[] quantity = new int[Food.getTotalFood()];
        
        for(int i=0; i<Food.getTotalFood(); i++){
                totalFood[i] = new Food();
        }
        
        System.arraycopy(food,0,totalFood,0,Food.getTotalFood());
        
        for(int i=0; i<Food.getTotalFood(); i++){
                quantity[i] = 0;
        }
        
        for(int i=0; i<FoodOrder.getTotalFoodOrder(); i++){
           // if(foodOrder[i].getFood().getFoodId() != null){
                for(int j=0; j<Food.getTotalFood(); j++){
                    //if(totalFood[j].getFoodId() != null){
                        if((totalFood[j].getFoodId()).equals((foodOrder[i].getFood()).getFoodId())){
                            quantity[j] += foodOrder[i].getQuantity();
                        }
                   // }
                }
           // }
        }
        
        System.out.printf("\n%23sDaily Summary Report       Date: ", " ");
        System.out.println(dateObj);
        System.out.printf("%23s====================\n", " ");
        
        System.out.printf("%-20s%5s%-10s%5s%10s%5s%s\n", "----------------"," ", "---------"," ", "----------", " ", "-----------");
        System.out.printf("%-20s%5s%-10s%5s%9s%6s%s\n", "   Food Type"," ", "  Price", " ",  "Quantity", " ", "Total Price");
        System.out.printf("%-20s%5s%-10s%5s%10s%5s%s\n", "----------------"," ", "---------"," ", "----------", " ", "-----------");
        
        double totalEarned = 0;
        
        for(int i=0;i<Food.getTotalFood();i++){
            if(totalFood[i].getFoodId() != null){
                System.out.printf("%-21s%5sRM %.2f%5s%10d%7sRM %8.2f\n", totalFood[i].getFoodType(), " ", totalFood[i].getPrice()," ", quantity[i], " ", (quantity[i] * totalFood[i].getPrice()));
                totalEarned += quantity[i] * totalFood[i].getPrice();
            }
            else{
                break;
            }
        }
        
        System.out.println("==================================================================");
        System.out.print("Total Daily Earned:");
        System.out.printf("%36sRM%9.2f\n", " ", totalEarned);
        System.out.println("==================================================================\n");
    }
}
