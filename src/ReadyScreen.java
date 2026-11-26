public class ReadyScreen implements OrderObserver{

    @Override
    public void update(String event, Drink d, int OrderNumber) {
        if (event.equalsIgnoreCase("Ready")) {
            System.out.println("Order " + OrderNumber + " is ready");
        }
    }
}
