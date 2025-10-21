/**
 * this is the flight class extends from service
 * Laura Hu
 * ITP 265, tea section
 * cherryhu@usc.edu
 */
package model;

import java.time.*;
public class Flight extends Service implements Transportation {
    private String flightNum;
    private LocalDate departureDate;
    private LocalDate arrivalDate;
    private LocalTime departureTime;
    private LocalTime arrivalTime;
    private String departurePlace;
    private String arrivalPlace;
    private SeatClass seatType;
    private double distance;
    private double length;
    private boolean withLuggage;
    private final double LUGGAGE_PRICE = 50;


    public Flight(String name, double price, int quantity, String flightNum, LocalDate departureDate,
                  LocalDate arrivalDate, LocalTime departureTime, LocalTime arrivalTime, String departurePlace,
                  String arrivalPlace, SeatClass seatType, double distance, double length, boolean withLuggage) {
        super(name, price, quantity);
        this.flightNum = flightNum;
        this.departureDate = departureDate;
        this.arrivalDate = arrivalDate;
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
        this.departurePlace = departurePlace;
        this.arrivalPlace = arrivalPlace;
        this.seatType = seatType;
        this.distance = distance;
        this.length = length;
        this.withLuggage = withLuggage;
    }


    public String getFlightNum() {
        return flightNum;
    }

    public LocalDate getDepartureDate() {
        return departureDate;
    }

    public LocalDate getArrivalDate() {
        return arrivalDate;
    }

    public LocalTime getDepartureTIme() {
        return departureTime;
    }

    public LocalTime getArrivalTime() {
        return arrivalTime;
    }

    public String getDeparturePlace() {
        return departurePlace;
    }

    public String getArrivalPlace() {
        return arrivalPlace;
    }

    public SeatClass getSeatType() {
        return seatType;
    }

    public double getDistance() {
        return distance;
    }

    public double getLength() {
        return length;
    }

    public boolean isWithLuggage() {
        return withLuggage;
    }

    public void setWithLuggage(boolean withLuggage) {
        this.withLuggage = withLuggage;
    }

    public void setSeatType(SeatClass seatType) {
        this.seatType = seatType;
    }

    /**
     * based on user's choice of arrival, departure and date preference, check whether this flight is suitable
     * @param: departurePlace, arrivalPlace, dateDeparture
     * @return: true if all parameters equal, false otherwise
     */

    public boolean checkSuitable(String departurePlace, String arrivalPlace, LocalDate dateDeparture) {
        return this.getDeparturePlace().equalsIgnoreCase(departurePlace) && this.getArrivalPlace().equalsIgnoreCase(arrivalPlace)
                && this.getDepartureDate().equals(dateDeparture);
    }


    /**
     * the method to check whether this flight is a suitable flight to form a roundTrip with the departure flight
     * @param comeDeparturePlace, comeArrivalPlace, are the departure and arrival place of the fight the user come
     * @param dateReturn: the date of return
     * @return true if it can form roundTrip, false otherwise
     */
    public boolean checkRoundTrip(String comeDeparturePlace, String comeArrivalPlace, LocalDate dateReturn){
        return this.getDepartureDate().equals(dateReturn) && this.getDeparturePlace().equalsIgnoreCase(comeArrivalPlace)
                && this.getArrivalPlace().equalsIgnoreCase(comeDeparturePlace);
    }

    public boolean equals(Object o){
        if (!super.equals(o)) {return false;}
        else {
            Flight other = (Flight) o;
            // if they are both Flight object and have same quantity, name and price, check their flight number and seatTYpe
            return getFlightNum().equals(other.getFlightNum()) && getSeatType().equals(other.getSeatType())
                    && isWithLuggage()==other.isWithLuggage();
        }
    }

    @Override
    public int hashCode() {
        int result = super.hashCode();
        long temp;
        result = 31 * result + (flightNum != null ? flightNum.hashCode() : 0);
        result = 31 * result + (seatType != null ? seatType.hashCode() : 0);
        result = 31 * result + (withLuggage ? 1 : 0);
        return result;
    }

    /**
     * compare the order of different flight, first order by length from low to high, then by price from low to high
     * then by quantity of ticket from large to small
     */
    public final int compareTo(Flight f) {
        double differencePrice = getPrice() - f.getPrice();
        double differenceLength = getLength() - f.getLength();
        int differenceQuantity = f.getQuantity() - getQuantity();
        int num = 0;
        if (Math.abs(differenceLength) <= 0.001){// if they have the same time duration, compare the price
            if (Math.abs(differencePrice) <= 0.001) { // if they also have the same price, compare the quantity
                num = differenceQuantity;
            }
            else if (differencePrice >= 0) {num = 1;}
            else if (differencePrice < 0) {num =-1;}
        }
        else if (differenceLength >= 0) {num = 1;}
        else {num = -1;}
        return num;
    }

    /**
     * calculate the total price (which is the ticket price plus the price of luggage tag
     * @return the total price
     */
    public double getTotalPrice() {
        if (isWithLuggage()) {
            return getPrice() + LUGGAGE_PRICE;
        }
        else {return getPrice();}
    }

    public String toString() {
        String str = "";
        if (isWithLuggage()){str = "with luggage tag (extra $" + LUGGAGE_PRICE + ")";}
        else {str = "without luggage tag"; }
        return super.toString() + "From " + getDeparturePlace() + " to " + getArrivalPlace() +
                "departure on " + getDepartureDate() + " " + getDepartureTIme()
                + ", arrive on " + getArrivalDate() + " "  + getArrivalTime()
                + ", seat type = " + getSeatType() + ", " + str + ", total price = $" + getTotalPrice();
    }

    public final String toFileString(String delim){
        return "Flight" + delim +  getName() + delim + getPrice() + delim + getQuantity() + delim
                + getFlightNum() + delim + getDepartureDate() + delim + getArrivalDate() + delim + getDepartureTIme()
                + delim + getArrivalTime() + delim + getDeparturePlace() + delim + getArrivalPlace() + delim +
                getSeatType() + delim + getDistance() + delim + getLength() + delim + isWithLuggage();
    }
}
