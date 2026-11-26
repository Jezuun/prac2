import java.util.*;
public class CoffeeModel
{
 private List<Drink> drinks = new ArrayList<>();
 private List<OrderObserver> observers = new ArrayList<>();


 public void addObserver(OrderObserver o)
 {
  observers.add(o);
 }

 public void notifyObservers(String event, Drink d, int numbers){
     for (OrderObserver o : observers){
         o.update(event,d,numbers);
     }
 }

 public void placeOrder(String name, String size){

     int price = 0;
     if (size.equalsIgnoreCase("S")){
         price = 3;
     }
     if (size.equalsIgnoreCase("M")){
         price = 4;
     }
     if (size.equalsIgnoreCase("L")){
         price = 5;
     }
     drinks.add(new Drink(drinks.size()+1,name,size,price,"PLACED"));
     System.out.println("Order Placed : "+drinks.size());
 }

 public void isReady(int orderNum){
     for (Drink d : drinks){
         if (orderNum==d.getOrderNumber()){
             if (d.getStatus().equalsIgnoreCase("READY")){
                 System.out.println("Order Ready : "+orderNum);
                 return;
             }
             System.out.println("Order Not Ready : "+orderNum);
              return;
         }
         System.out.println("Wrong order Number please type a proper number");
         return;
     }
 }

 public void markReady(int orderNumber){
     for (Drink d : drinks){
         if (orderNumber==d.getOrderNumber()){
             d.setStatus("READY");
         }
     }
     System.out.println("Order Marked/Ready : "+orderNumber);
 }

    public void getDrinks() {
     for (Drink d : drinks){
         System.out.println("Order : " + d.getOrderNumber() + "Item :" + d.getName());
     }
    }

    public void setDrinks(List<Drink> drinks) {
        this.drinks = drinks;
    }

    public List<OrderObserver> getObservers() {
        return observers;
    }

    public void setObservers(List<OrderObserver> observers) {
        this.observers = observers;
    }

    public void showWaiting(){
     drinks.stream()
             .filter(n -> n.getStatus().equalsIgnoreCase("Placed"))
             .forEach(n -> System.out.println("Order : "+n.getOrderNumber() + n.getName() + "Waiting to be finished"));
    }

    public void readyCounter(){
     long readyDrinks = drinks.stream().filter(n -> n.getStatus().equalsIgnoreCase("Ready")).count();
     System.out.println("Amount of Orders Ready : "+readyDrinks);
    }

    public void TotalSales(){
     double totalSales =
        drinks.stream()
                .map(n -> n.getPrice())
                .reduce(0.0, Double::sum);
     System.out.println("Total Sales : "+totalSales);
    }

    public void namesToUpperCase(){
     List<String> uppercaseDrinks = new ArrayList<>();
        uppercaseDrinks.addAll(drinks.stream()
                .map(n -> n.getName().toUpperCase())
                .toList());
    }

    public void viewOrderReports(){
     CoffeeModel cm = new CoffeeModel();
     System.out.println("Order Report : ");
     System.out.println("\n"+"Orders waiting");
     cm.showWaiting();
     System.out.println("\n"+"Orders ready");
     cm.readyCounter();
     System.out.println("\n"+"Total Sales so far");
     cm.TotalSales();
     System.out.println("\n"+"Orders in Uppercase");
     cm.namesToUpperCase();
    }



}
