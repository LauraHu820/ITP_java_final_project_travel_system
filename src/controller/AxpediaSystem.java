
package controller;

import model.UserPackage.*;
import model.*;
import view.*;
import controller.*;
import java.io.*;
import java.util.*;
import java.util.Map.Entry;
import java.time.*;


/**
 * This is the main system of the project. It will firt print out menu and then let user to choose which service
 * they want to take (depend on whether they are administrator or customer)
 *
 * @author Laura Hu
 * Fall 2023, ITP 265, Tea Section
 * Email: cherryhu@usc.edu
 */


public class AxpediaSystem {
    private Map<ServiceType, List<Service>> storeService;
    private List<Service> allService;
    private Map<UserType, List<User>> storeUser;
    private List<User> allUser;
    private User currentUser;
    private BFF helper;


    public AxpediaSystem() {
        storeService = AxpediaService.setUpServiceMap();
        storeUser = AxpediaService.setUpUserMap();
        allService = AxpediaService.setUpServiceList();
        allUser = AxpediaService.setUpUserList();
        helper = new BFF();
    }

    /**
     * the method to display the menu and let user choose option, then perform different function based on
     * users' choice.
     */
    public void run() {
        helper.print("Welcome to the Axpedia.");
        boolean quit = false;
        while (!quit) {
            helper.print(Menu.getMenu());
            Menu m = Menu.getOption(helper.inputInt("please select your option: ", 0, 8));
            switch (m) {
                case LOGIN_CREATE:
                    loginOrCreate();
                    break;
                case LOG_OUT:
                    logout();
                    break;
                case DISPLAY_ALL_SERVICE:
                    displayAllService();
                    break;
                case BOOK_SERVICE:
                    bookService();
                    break;
                case VIEW_BOOKLIST:
                    viewBooklist();
                    break;
                case DISPLAY_ALL_USERS:
                    displayAllUser();
                    break;
                case ADD_SERVICE:
                    addService();
                    break;
                case DELETE_SUSPICIOUS_CUSTOMER:
                    deleteCustomer();
                    break;
                case QUIT:
                    quit = true;
                    break;
            }
            if(!quit){
            helper.input("Hit enter to continue.");
            }
        }
        helper.print("Goodbye, have a nice day!");
    }

    /**
     * this method help user to login or create account
     * if login ask user to enter userID, if it is in the userlist, then we ask for the password. if the password is not
     * correct, then we allow him to try for another 3 times, if he still fails, we don't let him login
     * if the username is not in the list, we ask him to create new account, including ask him to enter password twice.
     */
    public void loginOrCreate(){
        if (currentUser != null) {helper.print("Already login!");}
        else {
            String choice = helper.input("Do you want to login or create new account (enter login or new account)"
                    , "login", "new account");
            if (choice.equalsIgnoreCase("login")) {
                login();
            } else {
                createAccount();
            }
        }
    }

    /**
     * this method is the helper method for login or create, it help user to login (or not)
     */
    private void login() {
        User user = userInList(helper.input("Please enter your user ID: "));
        boolean loginStatus = true;
        if (user != null){
            String password = helper.input("Please enter your password: ");
            if (!user.checkPassword(password)){ //if not correct, user has another 3 chances to enter the password
                int attempt = 0;
                while (!user.checkPassword(password) && attempt < 3){
                    password = helper.input("Password incorrect, enter again (you have " + (3-attempt) + " chances left) :");
                    attempt += 1;
                }
                if (attempt >= 3) {
                    helper.print("over 3 attempts, unable to log in");
                    loginStatus = false;
                }
            }

        }
        else { // if the user ID doesn't match, print out message
            helper.print("The user ID you enter doesn't exist!");
            loginStatus = false;
        }
        if (loginStatus){ // if successfully login print out message, currentUser change to the user
            helper.print("Successfully log in as " + user.getClass().getSimpleName());
            currentUser = user;
        }
    }

    /**
     * helper method for user to create account. I don't want any user to create account as administrator.
     * since administrators' account can only be created by the company, not by themselves, so this can only be used
     * to create customer account
     */
    private void createAccount(){
        String userID = helper.input("You can only create a customer account due to company regulation" +
                "\nPlease enter your userID (this is unique)");
        if (userInList(userID)!=null){// if the userID already exist, then unable to create the account
            helper.print("the userID already exist, unable to create this account");
        }
        else {
            String userName = helper.input("Enter the user name");
            String password1 = helper.input("Enter the password");
            String password2 = helper.input("Enter the password again");
            if (!password1.equals(password2)){
                helper.print("the password you enter doesn't match, unable to create this account");
            }
            else {// if password match, construct a new customer (isPrime should be false), and add it as the current user
                // also add it to the userList and map
                helper.print("Successfully created account, and automatically login");
                Customer c = new Customer(userName, password1, userID, false);
                addCustomer(c);
                currentUser = c;
            }
        }
    }

    /**
     * this is a helper method to check whether the user is in our all user list based on his userID
     * @param ID: the ID we want to check
     * @return: the user if we find him, null if we don't find him
     */
    private User userInList(String ID){
        User user = null;
        for(User u : allUser){
            if (u.getUserID().equals(ID)){// we don't use equalsIgnoreCase because upper/lower class matters
                user = u;
            }
        }
        return user;
    }

    /**
     * this is a helper method to add user into the allUser list, also add it to the storeUser map
     * can only be used to add customer
     */
    private void addCustomer(Customer c){
        allUser.add(c);
        storeUser.get(UserType.CUSTOMER).add(c);
    }

    public void logout(){// to logout, currentUser becomes null;
        if (currentUser == null) {helper.print("You haven't login yet");}
        else {
            currentUser = null;
            helper.print("successfully logout!");}
    }

    /**
     * print out all service in the format of service type: service info
     * we sort it before display
     */
    public void displayAllService(){
        for (ServiceType type : storeService.keySet()) {
            helper.print(type.name());
            Collections.sort(storeService.get(type));
            for (Service s : storeService.get(type)) {
                helper.print("\t" + s.toString());
            }
        }
    }


    /**
     * this method is used for user to book service, require user to login as customer
     */
    public void bookService(){
        // if the user hasn't login or is not a customer, he cannot book service
        if (currentUser == null || (currentUser instanceof Administrator)){
            helper.print("You cannot book Service yet, please log in as customer first.");
        }

        else{
            // of he is a customer, ask him what service he wants to book
            String option = helper.input("What service you want to book? (FLight or Hotel)", "flight", "hotel");

            // for all services, there are two ways for him to search for flights. One is to search among all flights
            // the other is by place and time
            int choice = helper.inputInt("What method do you want to use to book the service?" +
                    "\n1: search for service by looking at all services " +
                    "\n2: search by enter your date and place", 1,2);

            if (option.equalsIgnoreCase("flight")){
                // first get the list of all flights
                List<Service> flight = storeService.get(ServiceType.FLIGHT);
                Service f = null; // this is the flight service

                // if he want search among all flights, ask him to enter the number of the flight, and
                // we add it into his bookList
                if (choice == 1) {
                    helper.print("please enter the index of the flight you want to book");
                    f = flight.get(getOneService(flight));
                    int quantity = helper.inputInt("How many fight ticket you wanna book? (cannot exceed the total quantity", 1, f.getQuantity());
                    ((Customer) currentUser).addServiceToList(f, quantity);
                    helper.print("service add to your bookList");
                }

                // if the user want to search by place and time
                // we also allow user to find the round trip possibility
                else{
                    // construct a list to store suitable flight;
                    List<Service> departureFlight = new ArrayList<>();
                    List<Service> backFlight = new ArrayList<>();

                    // first ask user to enter the time and place
                    LocalDate date = getDateFromUser();
                    String departure = helper.input("Enter the departure place");
                    String arrival = helper.input("Enter the arrival place");

                    searchFlight(f, flight, departureFlight, date, departure, arrival);

                    // if allow for roundTrip, use the check roundTrip method in flight to get the suitable flight
                    if (helper.inputYesNo("Do you want to search for round trip?")) {
                        Service fBack = null;
                        helper.print("Enter you date of return");
                        LocalDate returnDay = getDateFromUser();
                        // we switch the arrival and departure for back flight
                        searchFlight(fBack, flight, backFlight, returnDay, arrival, departure);
                    }
                }

            }

            // then we check for the hotel service
            else {
                List<Service> hotel = storeService.get(ServiceType.HOTEL);
                Service h = null;
                if (choice == 1) {
                    helper.print("please enter the index of the hotel you want to book");
                    h = hotel.get(getOneService(hotel));
                    int quantity = helper.inputInt("How many rooms you wanna book? (cannot exceed the total quantity", 1, h.getQuantity());
                    ((Customer) currentUser).addServiceToList(h, quantity);
                    helper.print("service add to your bookList");
                }
                else {
                    List<Service> suitableHotel = new ArrayList<>();
                    LocalDate date = getDateFromUser();
                    String place = helper.input("Enter the place to live in");

                    searchHotel(h, hotel, suitableHotel, date, place);
                }

            }
        }
    }

    /**
     * this is the helper method to search for suitable flight
     * @param f: the Service (Flight) object to store the choice of flight
     * @param allFlight: the list containing all flight
     * @param departureFlight: the list containing all suitable flight
     * @param date: date user prefer
     * @param departure: place user need to depart
     * @param arrival: place of arrival
     */
    private void searchFlight(Service f, List<Service> allFlight, List<Service> departureFlight, LocalDate date, String departure, String arrival) {

        // then we check the suitable flight of that date and place by looping through all flight
        for (Service oneFlight : allFlight) {
            if (((Flight) oneFlight).checkSuitable(departure, arrival, date)) {
                departureFlight.add(oneFlight);
            }
        }

        // if there is no suitable flight, print out message
        if (departureFlight.isEmpty()) {
            helper.print("no suitable flight is found");
        } else {
            helper.print("please select the ticket go to your destination (by index)");
            f = departureFlight.get(getOneService(departureFlight));
            int quantity = helper.inputInt("How many fight ticket you wanna book for departure? (cannot exceed the total quantity", 1, f.getQuantity());
            ((Customer) currentUser).addServiceToList(f, quantity);
            helper.print("Service add to your bookList");

        }
    }

    /**
     * this is a helper method to search for suitable hotel room
     * @param h: the hotel object to store the final choice
     * @param allHotel: list of all hotel
     * @param suitableHotel: list containing all suitable hotel
     * @param date: date to live in hotel
     * @param place: place of hotel
     */
    private void searchHotel(Service h, List<Service> allHotel, List<Service> suitableHotel, LocalDate date, String place) {

        // then we check the suitable flight of that date and place by looping through all flight
        for (Service oneHotel : allHotel) {
            if (((Hotel) oneHotel).checkRoom(place, date)) {
                suitableHotel.add(oneHotel);
            }
        }

        // if there is no suitable hotel, print out message
        if (suitableHotel.isEmpty()) {
            helper.print("no suitable hotel is found");
        } else {
            helper.print("please select the hotel (by index)");
            h = suitableHotel.get(getOneService(suitableHotel));
            int quantity = helper.inputInt("How many rooms you wanna book? (cannot exceed the total quantity", 1, h.getQuantity());
            ((Customer) currentUser).addServiceToList(h, quantity);
            helper.print("Service add to your bookList");
        }
    }


    /**
     * this method ask user to enter year, month and day, then convert it into LocalDate
     */
    private LocalDate getDateFromUser(){
        int year = helper.inputInt("Enter the year: ", 2000, 3000);
        int month = helper.inputInt("Enter the month: ", 1, 12);
        int date = helper.inputInt("Enter the date: ", 1, 30);
        LocalDate day = LocalDate.of(year,month,date);
        return day;
    }

    /**
     * this is a helper method to get time from user
     * @return
     */
    private LocalTime getTimeFromUser(){
        int hour = helper.inputInt("Enter the hour: ", 0, 24);
        int minute = helper.inputInt("Enter the minute: ", 0, 60);
        LocalTime time = LocalTime.of(hour, minute);
        return time;
    }

    /**
     * this is helper method that first print out a service list, then ask user to enter the index of one
     * specific service
     * @return: the number the user enter
     */
    private int getOneService(List<Service> list){

        String serviceList = "";
        int i = 0;
        Collections.sort(list);
        for (Service s : list){
            serviceList +=  i + " " + s.toString() + "\n";
            i++;
        }
        return helper.inputInt(serviceList, 0, i-1);
    }

    /**
     * return the number of user of his choice
     * @param list
     * @return: number
     */
    private int getOneUser(List<User> list){

        String UserList = "";
        int i = 0;

        for (User s : list){
            UserList +=  i + " " + s.toString() + "\n";
            i++;
        }
        return helper.inputInt(UserList, 0, i-1);
    }

    /**
     * this method need customer to first login
     * then display all bookList service
     * if there is no service in the list, print out "no service found"
     */
    public void viewBooklist(){
        if(currentUser == null || currentUser instanceof Administrator){
            helper.print("Need to login first!");
        }
        else{
            Map<Service, Integer> serviceList = ((Customer)currentUser).getBookList();
            if (serviceList.isEmpty()){helper.print("no service has been added yet");}
            else {
                helper.print(((Customer) currentUser).listToString());
            }
        }
    }

    /**
     * this method can display all users, but need to first login us administrator
     */
    public void displayAllUser(){
        if (currentUser==null || currentUser instanceof Customer){
            helper.print("need to login us an administrator first!");
        }
        else{
            for (UserType type : storeUser.keySet()) {
                helper.print(type.name());
                for (User u : storeUser.get(type)) {
                    helper.print("\t" + u.toString());
                }
            }
        }
    }

    /**
     * this method can add service to the orginal service list and service map, but need to login use administrator
     */
    public void addService(){
        //todo
        Service s;
        String choice = helper.input("which service you wanna add? (flight or hotel)","flight", "hotel");
        String name = helper.input("Enter the name of the service: ");
        double price = helper.inputDouble("Enter the price of the service: ");
        int quantity = helper.inputInt("Enter the quantity of the service");
        if (choice.equalsIgnoreCase("flight")){
            String flightNum = helper.input("Enter the flightNum: ");
            helper.print("Enter the departure date: ");
            LocalDate departureDate = getDateFromUser();
            helper.print("Enter the arrival date: ");
            LocalDate arrivalDate = getDateFromUser();
            helper.print("Enter the departure time: ");
            LocalTime departureTime = getTimeFromUser();
            helper.print("Enter the arrival time: ");
            LocalTime arrivalTime = getTimeFromUser();
            String departurePlace = helper.input("Enter the departure place: ");
            String arrivalPlace = helper.input("Enter the arrival place: ");
            SeatClass seatType = SeatClass.valueOf(helper.input("Enter the seat class (FIRST_CLASS, BUSINESS_CLASS, ECONOMIC_CLASS): ",
                    "FIRST_CLASS", "BUSINESS_CLASS", "ECONOMIC_CLASS"));
            double distance = helper.inputDouble("Enter the distance: ");
            double length = helper.inputDouble("Enter the time duration: ");
            boolean withLuggage = helper.inputYesNo("Does it contain luggage ticket? ");
            s = new Flight(name, price, quantity, flightNum, departureDate, arrivalDate, departureTime, arrivalTime,
            departurePlace, arrivalPlace, seatType, distance, length, withLuggage);
        }

        else{
            String location = helper.input("Enter the location of the hotel: ");
            RoomType room = RoomType.valueOf(helper.input("Enter the room type (SINGLE_BED, DOUBLE_BED, LUXURY_SUITE): ",
                    "SINGLE_BED", "DOUBLE_BED", "LUXURY_SUITE").toUpperCase());;
            double rating = helper.inputDouble("Enter the rating: ");
            helper.print("Enter the date: ");
            LocalDate date = getDateFromUser();
            boolean containBreakfast = helper.inputYesNo("Does it contain breakfast?");
            s = new Hotel(name, price, quantity, location, room, rating, date, containBreakfast);
        }
        allService.add(s);
        storeService.get(ServiceType.valueOf(choice.toUpperCase())).add(s);
    }

    /**
     * after you login us administrator, you can delete suspicious customers who violate the regulation of the company
     */
    public void deleteCustomer(){
        User u = allUser.get(getOneUser(allUser));
        allUser.remove(u);
        storeUser.get(UserType.getUserType(u.getClass().getSimpleName())).remove(u);
        helper.print("Secussfully delete");
    }


    public static void main(String[] args){
        AxpediaSystem a = new AxpediaSystem();
        a.run();
    }
}
