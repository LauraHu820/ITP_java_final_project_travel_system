package controller;

import model.*;
import model.UserPackage.*;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.PrintWriter;
import java.time.*;
import java.util.*;

/**
 * this is a class that help us to read files in the controller and create Flight/hotel object based on
 * file value. It also help us to add new service to the file
 * Laura Hu, Tea section
 * cherryhu@usc.edu
 */

public class AxpediaService {
    public static final String FLIGHT_FILE_SHORT = "/home/controller/flights.csv";
    public static final String HOTEL_FILE_SHORT = "/home/controller/hotel.csv";
    public static final String FLIGHT_FILE_LONG = "/Users/hyc/Desktop/大四下/itp265/ITP 265/FinalProjectTravel/src/controller/flights.csv";
    public static final String HOTEL_FILE_LONG = "/Users/hyc/Desktop/大四下/itp265/ITP 265/FinalProjectTravel/src/controller/hotels.csv";
    public static final String USER_FILE_SHORT = "/home/controller/users.csv";
    public static final String USER_FILE_LONG = "/Users/hyc/Desktop/大四下/itp265/ITP 265/FinalProjectTravel/src/controller/users.csv";


    /**
    public static void main(String[] args){//test
        List<User> allUser = setUpUserList();
        Map<UserType, List<User>> user = setUpUserMap();
        System.out.print(user);
    }
     */

    /**
     * this method read the file and add those object into the list of service
     * @param file_short: short name of file path
     * @param file_long: longer version of file path
     * @param list: list of service
     */
    private static void readFile(String file_short, String file_long,  List<Service> list) {
        String fileName = file_short;
        boolean read = true, triedAlt = false;
        do {
            try (FileInputStream fis = new FileInputStream(fileName);
                 Scanner scan = new Scanner(fis)) {  // NOTE: resources will be closed automatically with this try block
                if (scan.hasNext()) {
                    String header = scan.nextLine();
                    while (scan.hasNextLine()) {
                        String line = scan.nextLine();
                        Service s = parseStringIntoService(line);
                        if (s != null) {
                            list.add(s);
                        }
                    }
                } else {
                    java.lang.System.err.println("File was empty: " + fileName);
                }
                read = true;
            } catch (IOException e) {
                java.lang.System.err.println("Name File not found, trying long version: " + file_long);
                read = false; //to force a second try
                if (!triedAlt) {
                    fileName = file_long;
                    triedAlt = true;
                } else {
                    java.lang.System.err.println("Neither file name worked. Try to fix it. Exiting program.");
                    java.lang.System.exit(1);
                }
            }
        }while(!read);
    }

    private static void readFileUser(String file_short, String file_long,  List<User> list) {
        String fileName = file_short;
        boolean read = true, triedAlt = false;
        do {
            try (FileInputStream fis = new FileInputStream(fileName);
                 Scanner scan = new Scanner(fis)) {  // NOTE: resources will be closed automatically with this try block
                if (scan.hasNext()) {
                    String header = scan.nextLine();
                    while (scan.hasNextLine()) {
                        String line = scan.nextLine();
                        User u = parseStringIntoUser(line);
                        if (u != null) {
                            list.add(u);
                        }
                    }
                } else {
                    java.lang.System.err.println("File was empty: " + fileName);
                }
                read = true;
            } catch (IOException e) {
                java.lang.System.err.println("Name File not found, trying long version: " + file_long);
                read = false; //to force a second try
                if (!triedAlt) {
                    fileName = file_long;
                    triedAlt = true;
                } else {
                    java.lang.System.err.println("Neither file name worked. Try to fix it. Exiting program.");
                    java.lang.System.exit(1);
                }
            }
        }while(!read);
    }

    /**
     * this is a helper method that help us to parse each line of the file into service object
     * @param line: the string line that will be parsed
     * @return: a service object
     */
    private static Service parseStringIntoService(String line) {

        Service service = null;
        try {

            Scanner sc = new Scanner(line);
            sc.useDelimiter(",");
            String type = sc.next();
            String rest = sc.nextLine();
            if(type.equalsIgnoreCase("Flight")) {// if it is Flight object
                service = parseFlight(rest);
            }
            else if(type.equalsIgnoreCase("Hotel")) {
                service = parseHotel(rest);

            }else {
                java.lang.System.err.println("Unknown category in file: " + type);
            }

        }
        catch(Exception e) {
            java.lang.System.err.println("Error reading line of file: " + line + "\nerror; " + e);
        }
        return service;
    }

    /**
     * similar method to parse user into object
     * @param line: line in file
     * @return: user object
     */
    private static User parseStringIntoUser(String line) {

        User u = null;
        try {

            Scanner sc = new Scanner(line);
            sc.useDelimiter(",");
            String type = sc.next();
            String rest = sc.nextLine();
            if(type.equalsIgnoreCase("Customer")) {// if it is Flight object
                u = parseCustomer(rest);
            }
            else if(type.equalsIgnoreCase("Administrator")) {
                u = parseAdmin(rest);

            }else {
                java.lang.System.err.println("Unknown category in file: " + type);
            }

        }
        catch(Exception e) {
            java.lang.System.err.println("Error reading line of file: " + line + "\nerror; " + e);
        }
        return u;
    }

    /**
     * this is a helper method to parse the flight object from string to flight class
     * @param line: string line from the file
     * @return: flight object that we created
     */
    private static Flight parseFlight(String line) {
        Flight flight = null;
        try {
            Scanner sc = new Scanner(line);
            sc.useDelimiter(",");

            String name = sc.next();
            double price = sc.nextDouble();
            int quantity = sc.nextInt();
            String flightNum = sc.next();
            LocalDate departureDate = LocalDate.parse(sc.next());
            LocalDate arrivalDate = LocalDate.parse(sc.next());
            LocalTime departureTime = LocalTime.parse(sc.next());
            LocalTime arrivalTime = LocalTime.parse(sc.next());
            String departurePlace = sc.next();
            String arrivalPlace = sc.next();
            SeatClass seat = SeatClass.valueOf(sc.next());
            double distance = sc.nextDouble();
            double timeDuration = sc.nextDouble();
            boolean luggage = sc.nextBoolean();

            flight = new Flight(name,price,quantity,flightNum,departureDate,arrivalDate,departureTime,arrivalTime,
                    departurePlace,arrivalPlace,seat,distance,timeDuration,luggage);

        }
        catch(Exception e) {
            java.lang.System.err.println("Error reading line of file: " + line + "\nerror; " + e);
            e.printStackTrace();
        }
        return flight;
    }


    /**
     * this method is to help us parse the line string into hotel object
     * @param line: the string line to parse
     * @return: the hotel object
     */
    private static Hotel parseHotel(String line) {
        Hotel hotel = null;
        try {
            Scanner sc = new Scanner(line);
            sc.useDelimiter(",");

            String name = sc.next();

            double price = sc.nextDouble();
            int quantity = sc.nextInt();
            String location = sc.next();
            RoomType room = RoomType.valueOf(sc.next());
            double rating = sc.nextDouble();
            LocalDate date = LocalDate.parse(sc.next());
            boolean breakfast = sc.nextBoolean();

            hotel = new Hotel(name,price,quantity,location,room, rating, date, breakfast);


        }
        catch(Exception e) {
            java.lang.System.err.println("Error reading line of file: " + line + "\nerror; " + e);
            e.printStackTrace();
        }
        return hotel;
    }

    /**
     * this method parse the line the customer file into customer object
     * @param line: line in the file
     * @return: customer object
     */
    private static Customer parseCustomer(String line) {
        Customer c = null;
        try {
            Scanner sc = new Scanner(line);
            sc.useDelimiter(",");

            String userName = sc.next();
            String password = sc.next();
            String userID = sc.next();
            boolean isPrime = sc.nextBoolean();
            Map<Service, Integer> bookList = new HashMap<>();

            c = new Customer(userName,password,userID,isPrime,bookList);


        }
        catch(Exception e) {
            java.lang.System.err.println("Error reading line of file: " + line + "\nerror; " + e);
            e.printStackTrace();
        }
        return c;
    }

    // similar method to parse administrator into object
    private static Administrator parseAdmin(String line) {
        Administrator a = null;
        try {
            Scanner sc = new Scanner(line);
            sc.useDelimiter(",");

            String userName = sc.next();
            String password = sc.next();
            String userID = sc.next();
            int salary = sc.nextInt();

            a = new Administrator(userName,password,userID,salary);


        }
        catch(Exception e) {
            java.lang.System.err.println("Error reading line of file: " + line + "\nerror; " + e);
            e.printStackTrace();
        }
        return a;
    }

    /**
     * this method can add a service object to the file
     * @param s: the service object to add
     * @return true is add, false if not
     */
    public static boolean writeServiceToFile(Service s, String fileName) {
        boolean good = false;
        try (PrintWriter pw = new PrintWriter(new FileOutputStream(fileName, true))) {
                        pw.print("\n"+s.toFileString(","));
            good = true;
        } catch (IOException e) {
            java.lang.System.err.println("Error writing items to file." + "hotels.csv" + " error: " +e );

        }
        return good;

    }

    /**
     * this method return a list of service that is already in the file
     * @return
     */
    public static List<Service> setUpServiceList() {
        List<Service> allService = new ArrayList<>();
        readFile(FLIGHT_FILE_SHORT, FLIGHT_FILE_LONG, allService);
        readFile(HOTEL_FILE_SHORT,HOTEL_FILE_LONG , allService);

        return allService;
    }

    /**
     * similar method return a list of user that is already in users file
     * @return
     */
    public static List<User> setUpUserList() {
        List<User> allUsers = new ArrayList<>();
        readFileUser(USER_FILE_SHORT, USER_FILE_LONG, allUsers);

        return allUsers;
    }

    /**
     * a method to store service in the format of map
     * @return
     */
    public static Map<ServiceType, List<Service>> setUpServiceMap(){
        Map<ServiceType, List<Service>> map = new HashMap<>();
        for(ServiceType type: ServiceType.values()) {
            map.put(type, new ArrayList<Service>() ) ;
        }
        List<Service> list = setUpServiceList();
        for(Service s: list){
            ServiceType sType = ServiceType.getServiceType(s.getClass().getSimpleName());
            map.get(sType).add(s);
        }
        return map;
    }

    /**
     * similar method to save user as a map, with kep us the type of users
     * @return
     */
    public static Map<UserType, List<User>> setUpUserMap(){
        Map<UserType, List<User>> map = new HashMap<>();
        for(UserType u: UserType.values()) {
            map.put(u, new ArrayList<User>() ) ;
        }
        List<User> list = setUpUserList();
        for(User u: list){
            UserType uType = UserType.getUserType(u.getClass().getSimpleName());
            map.get(uType).add(u);
        }
        return map;
    }

}
