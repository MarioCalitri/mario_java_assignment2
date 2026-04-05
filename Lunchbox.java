
import java.security.SecureRandom;
public class Lunchbox {
   // fields
  private String customerName; 
  private String mainItem;
  private int quantity;
  private double price;
  private boolean isDelivered;
   // constructors
  public Lunchbox() {
      isDelivered = false;
  }
  public Lunchbox(String customerName, String mainItem, int quantity, double price) {
      this.customerName = customerName;
      this.mainItem = mainItem;
      this.quantity = quantity;
      this.price = price;
      this.mainItem = mainItem;
      this.isDelivered = isDelivered;
  }
      // getters
      public String getCustomerName() {
          return customerName;    
      }
      public String getmainItem() {
          return mainItem;
      }
      public int getquantity() {
          return quantity;
      }
      public double getprice() {
          return price;
      }
      public boolean isDelivered() {
          return isDelivered;
      }
      // setters
      public void setCustomerName (String CustomerName) {
          this.customerName = customerName;
      }
      public void setmainItem (String mainItem) {
          this.mainItem = mainItem;
      }
      public void setquantity (int quantity) {
          this.quantity = quantity;
      }
      public void setprice (double price) {
          this.price = price;
      }
      public void setisDelivered (boolean isDelivered) {
          this.isDelivered = false;
        }
        // math 
  public double calcCost() {
      return quantity * price;
  }  

  public void calDelivered() {
      isDelivered = true;
  }
public void printOrder() {
    System.out.println(customerName + " ordered " + " " + mainItem);
    System.out.println("Total: $" + calcCost());
    System.out.println("Delivered: " + isDelivered);
    
}

}

