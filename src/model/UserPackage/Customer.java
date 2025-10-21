package model.UserPackage;
import java.util.*;
import model.Service;
import model.*;
public class Customer extends User {
    /**
     * this is the customer class, each customer has its prime status, the bookList as a map and also the discount rate
     * this is the administrator class extends from user, it has the right to delete user or add service
     * Laura Hu
     * ITP 265, tea section
     * cherryhu@usc.edu
     */

    private boolean isPrime;
    private Map<Service, Integer> bookList;
    private final double DISCOUNT = 0.1;

    public Customer(String userName, String password, String userID, boolean isPrime) {
        super(userName, password, userID);
        this.isPrime = isPrime;
        this.bookList = new HashMap<>();
    }

    public Customer(String userName, String password, String userID, boolean isPrime, Map<Service, Integer> bookList) {
        super(userName, password, userID);
        this.isPrime = isPrime;
        this.bookList = bookList;
    }

    public boolean isPrime() {
        return isPrime;
    }

    /**
     * get the discount rate of the customer
     *
     * @return: the DISCOUNT if he is the prime member, 0 if he is not.
     */
    public double getDiscount() {
        if (isPrime()) {
            return DISCOUNT;
        } else {
            return 0;
        }
    }

    public Map<Service, Integer> getBookList() {
        return bookList;
    }

    public void setBookList(Map<Service, Integer> bookList) {
        this.bookList = bookList;
    }

    public void upgradePrime() {
        isPrime = true;
    }

    public void removePrime() {
        isPrime = false;
    }

    public String toString() {
        String prime = "(without prime)";
        if (isPrime()) {
            prime = "(with prime)";
        }
        return "Customer " + super.toString() + " " + prime;
    }

    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;

        Customer customer = (Customer) o;

        return bookList.equals(customer.bookList) && isPrime == customer.isPrime;
    }

    @Override
    public int hashCode() {
        int result = super.hashCode();
        result = 31 * result + bookList.hashCode();
        result = 31 * result + (isPrime ? 1 : 0);
        return result;
    }

    /**
     * add service into customer's book list. If the service is already in the book list, add it to the existing element
     * if it is not in the book list, add it as a new element
     * once the customer book that service, the quantity of the service should decrease by that amount
     *
     * @param s:        the service to add
     * @param quantity: number of quantity to add
     */
    public void addServiceToList(Service s, int quantity) {
        boolean exist = false;
        for (Service service : bookList.keySet()) {
            if (service.equals(s)) {
                bookList.replace(service, bookList.get(service) + quantity);
                exist = true;
            }
        }
        if(!exist){
        bookList.put(s, quantity);}

        s.sellService(quantity);
    }

    /**
     * calculate the total price for prime member after discount
     *
     * @param s: the service
     * @param i: the quantity he add to the list
     * @return: total price
     */
    public double getPrimePrice(Service s, int i) {
        return s.getPrice() * i * (1 - getDiscount());
    }

    /**
     * turn the bookList into a String
     * @return
     */
    public String listToString(){
        String listString = getUserName() + "'s Book List";
        for (Map.Entry<Service, Integer> pair : bookList.entrySet()){
            listString += "\n" + pair.getKey().toStringSimple() + ", book quantity = "  + pair.getValue()
                    + "total price = " + getPrimePrice(pair.getKey(), pair.getValue());
        }
        return listString;

    }
}

