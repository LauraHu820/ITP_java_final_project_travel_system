/**
 * this is the hotel class extends from service
 * Laura Hu
 * ITP 265, tea section
 * cherryhu@usc.edu
 */

package model;

import java.time.LocalDate;

public class Hotel extends Service {
    private String location;
    private RoomType room;
    private double rating;
    private LocalDate date;
    private boolean containBreakfast;
    private final double BREAKFAST_PRICE = 30;

    public Hotel(String name, double price, int quantity, String location, RoomType room, double rating, LocalDate date,
                 boolean containBreakfast) {
        super(name, price, quantity);
        this.location = location;
        this.room = room;
        this.rating = rating;
        this.date = date;
        this.containBreakfast = containBreakfast;
    }

    public void setRating(double rating) {
        this.rating = rating;
    }

    public void setContainBreakfast(boolean containBreakfast) {
        this.containBreakfast = containBreakfast;
    }

    public String getLocation() {
        return location;
    }

    public RoomType getRoom() {
        return room;
    }

    public double getRating() {
        return rating;
    }

    public LocalDate getDate() {
        return date;
    }

    public boolean isContainBreakfast() {
        return containBreakfast;
    }

    public boolean equals(Object o){
        if (!super.equals(o)) {return false;}
        else {
            Hotel other = (Hotel) o;
            // if they are both Flight object and have same quantity, name and price, check their flight number and seatTYpe
            return  getRoom().equals(other.getRoom())
                    && Math.abs(getRating()- other.getRating())<=0.001 && getDate().equals(other.getDate())
                    && isContainBreakfast()== other.isContainBreakfast();
        }
    }

    @Override
    public int hashCode() {
        int result = super.hashCode();
        long temp;
        result = 31 * result + (getRoom()!= null ? getRoom().hashCode() : 0);
        result = 31 * result + (getDate() != null ? getDate().hashCode() : 0);
        temp = Double.doubleToLongBits(getRating());
        result = 31 * result + (int) (temp ^ (temp >>> 32));
        result = 31 * result + (isContainBreakfast() ? 1 : 0);
        return result;
    }

    /**
     * compare two hotel service, first order them by price from low to high, then order by rating from high to low
     * then by the name of the hotel
     * @param h
     * @return
     */
    public final int compareTo(Hotel h) {
        double differencePrice = getPrice() - h.getPrice();
        double differenceRating = getRating() - h.getRating();

        int num = 0;
        if (Math.abs(differencePrice) <= 0.001){// if they have the same price, compare the rating
            if (Math.abs(differenceRating) <= 0.001) { // if they also have the same price, compare the quantity
                num = getName().compareTo(h.getName());
            }
            else if (differenceRating >= 0) {num = 1;}
            else if (differenceRating < 0) {num =-1;}
        }
        else if (differencePrice >= 0) {num = 1;}
        else {num = -1;}
        return num;
    }

    /**
     * check whether this hotel service is the one that satisfy the requirement of user
     * @param loc: user's requirement of location
     * @param date: user's required date
     * @return
     */
    public boolean checkRoom(String loc, LocalDate date) {
        return getLocation().equalsIgnoreCase(loc) && getDate().equals(date);
    }

    /**
     * calculate
     * @return
     */
    public double getTotalPrice() {
        if (isContainBreakfast()) {
            return getPrice() + BREAKFAST_PRICE;
        }
        else {return getPrice();}
    }

    public String toString() {
        String str = "";
        if (isContainBreakfast()){str = "contain breakfast (extra $" + BREAKFAST_PRICE + ")";}
        else {str = "without breakfast"; }
        return super.toString() + ", room type = " + getRoom() + ", " + str + ", total price = $" + getTotalPrice();
    }

    public final String toFileString(String delim){
        return "Hotel" + delim +  getName() + delim + getPrice() + delim + getQuantity() + delim + getLocation() + delim
                + getRoom() + delim + getRating() + delim + getDate() + delim + isContainBreakfast();
    }
}
