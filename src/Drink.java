public class Drink {
    private String name,size;
    private double price;
    private String status;
    private int OrderNumber;

    public Drink(int OrderNumber,String name, String size, double price, String status) {
        this.OrderNumber = OrderNumber;
        this.name = name;
        this.size = size;
        this.price = price;
        this.status = status;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

   public String getStatus() {
        return status;
   }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getSize() {
        return size;
    }

    public void setSize(String size) {
        this.size = size;
    }

    public int getOrderNumber() {
        return OrderNumber;
    }

    public void setOrderNumber(int orderNumber) {
        OrderNumber = orderNumber;
    }
}
