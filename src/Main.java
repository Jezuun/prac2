public class Main {
    public static void main(String[] args) {
    CoffeeModel coffeeModel = new CoffeeModel();
        coffeeModel.addObserver(new ReadyScreen());
        coffeeModel.addObserver(new SalesTracker());
        CoffeeView coffeeView = new CoffeeView(coffeeModel);
        coffeeView.run();
    }
}
