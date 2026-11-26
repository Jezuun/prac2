import java.util.*;
public class CoffeeView {
    private final CoffeeModel coffeeModel;
    private  CoffeeView coffeeView;
    Scanner sc = new Scanner(System.in);

    public CoffeeView(CoffeeModel coffeeModel) {
        this.coffeeModel = coffeeModel;
    }

    public void run(){

        System.out.println("Welcome to the Coffee shop");
        System.out.println("--------Choices-----------");
        System.out.println("1. Add Coffee");
        System.out.println("2. Check if order is ready");
        System.out.println("3. view orders ");
        System.out.println("4. view orders report");
        System.out.println("5. Exit");
        System.out.println("Please pick the number of the option");
        System.out.println("------------------------------------"+"\n");
        System.out.println("Choice : ");
        String input = sc.nextLine();
        if (input.equals("1")){
            System.out.println("Please enter the coffee name");
            String coffeeName = sc.nextLine();
            System.out.println("Please enter the coffee size (S(Small),M(Medium),L(Large)");
            String coffeeSize = sc.nextLine();
            coffeeModel.placeOrder(coffeeName,coffeeSize);
            run();
        }
        else if (input.equals("2")){
            System.out.println("Please enter Order ID(number)");
            int orderID = sc.nextInt();
            coffeeModel.isReady(orderID);
            run();
        }
        else if (input.equals("3")){
            coffeeModel.getDrinks();
            run();
        }
        else if (input.equals("4")){
            coffeeModel.viewOrderReports();
            run();
        }
        else if (input.equals("5")){
            System.exit(0);
        }
        else {
            System.out.println("Invalid input");
        }
    }
}
