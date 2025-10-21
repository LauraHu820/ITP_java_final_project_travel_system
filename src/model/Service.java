/**
 * this is the service class extends from user, it is abstract
 * Laura Hu
 * ITP 265, tea section
 * cherryhu@usc.edu
 */
package model;

public abstract class Service implements Comparable<Service> {
    private String name;
    private double price;
    private int quantity;

    public Service(String name, double price, int quantity) {
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((name == null) ? 0 : name.hashCode());
        long temp;
        temp = Double.doubleToLongBits(price);
        result = prime * result + (int) (temp ^ (temp >>> 32));
        return result;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;
        Service other = (Service) obj;
        return this.name.equalsIgnoreCase(other.name)
                && (Math.abs(this.price-other.price) < .0001);
    }

    public final int compareTo(Service s) {
        int num = (int) (price - s.price);
        if (num == 0) {
            if(Math.abs(price - s.price) <= .001) { // same price
                num = name.compareTo(s.name);
                if(num == 0 ) { //name same, compare the quantity. the one with more quantity will come first
                    num = s.quantity - quantity;
                }
            }
            else if (price < s.price){ // if the price is not the same and it is smaller than s.price
                num = -1;
            }
            else {
                num = 1;
            }
        }
        return num;
    }

    public String toString() {
        return toStringSimple() + ", quantity left = " + quantity;
    }

    public String toStringSimple() {
        return getClass().getSimpleName() + ": " + name + ", gross price = $" + price;
    }

    /**
     * this method decrease quantity by certain amount, indicating that the service is sold
     * if after sold the quantity still greater than 0, then we decrease, if we don't have enough quantity
     * we don't change, and return false
     */
    public boolean sellService(int n) {
        int afterSold = getQuantity()-n;
        boolean outcome = false;
        if (afterSold >= 0){
            setQuantity(afterSold);
            outcome = true;
        }
        return outcome;
    }

    public abstract double getTotalPrice();

    public abstract String toFileString(String delim);

}
