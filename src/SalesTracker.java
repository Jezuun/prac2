public class SalesTracker implements OrderObserver{
    private static double total = 0.00;
    @Override
    public void update(String event, Drink d, int OrderNumber) {
        if (event.equalsIgnoreCase("Placed")) {
          double price = d.getPrice();
          total = total + price;
          System.out.println("Total so far : " + total);
        }
    }
}
