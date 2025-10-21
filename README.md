Part 1: introduction
	This is a program which performs similar function as the Expedia website. It is a program that can help the customers to book their services for flights and hotels. 
  It also allows the administrators to regulate the service list and users list. The main method is in the “AxpediaSystem” java file 
  (while I also include main in AxpediaService file to test some methods in that file, I end up comment it out). To run this program, just run the “AxpediaSystsm”, 
  and then the menu will appear. Enter the index of each menu option will perform different function (or in Ed, just use the terminal to run the program).

Part 2: Overview
	First is the structure of the program. The Axpedia program using the CMV framework. In the controller package, we have “AxpediaSystem”, 
  which contains the main method and allows the interaction between users and the program itself. It is also the file that perform the main function of this service-booking website. 
  The second file is “AxpediaService”, which includes method to read file in csv format and write them into the hashmap or List. 
  It also includes function to add new service into the existing service file (csv file), but I didn’t implement it in the program. Three csv files in the controller package are:
  flights, hotels and users, storing the flight services, hotel services and all user’s information (both customers and administrators). 
	In the model package we have all POJO stuff. The first inheritance relation is the User relation. User is the parent class, and Administrator as well as Customer are subclass 
  extend from User class. All user class have the method to check the password and update password. Besides that, Customer class has variable isPrime to indicate whether he is a 
  prime user, and a bookList: a hashmap to store all the services that customer already book. For the Administrator, user can add service to an existing list.
  All parent classes and subclasses also have compareTo(), equals(), toString(), hashCode() .etc methods. 
  
  The second inheritance relation is Service relation. Service is the parent class which is abstract. It stores general information (like the name, price, quantity) 
  that each service shares. It also includes abstract method getTotalPrice to calculate the total price of each service based on whether they include luggage ticket (for flight) 
  or include breakfast (for hotel). Another abstract method is toFileString, which turn a service in to a Strfing in the format of csv file (I didn’t apply it on the website). 
  Two subclasses that extends from Service are Flight and Hotel. Flight class implements the interface Transportation. This interface has two abstract methods: checkSuitable,
  which returns a boolean depends on whether the flight is a suitable flight based on its place and time. checkRoundTrip, which checks whether a flight can form a round trip with 
  another trip based on the time between two flights and the location of them. The Hotel Class includes the method of checkroom to check the suitable hotel service based on the location and date. There are 5 enums in model: ServiceType, UserType, SeatClass (the seat class if flight), RoomType (different type of room for hotel), and Menu (menu for the AxpediaSyetem class). 
  In View package, I use the BFF as helper class to read file, and to allow the user input. 
  For we run the AxpediaSystem class, there will be 9 options show up on the menu. Depend on users’ different choice, the program will perform different functions:
  
  (1) Login and create account. When the user chooses this option, he will then be asked whether to login or create a new account. For login option, 
  he will only successfully login when he enters the correct user ID and password. If the user ID doesn’t exist, he cannot login. If the password is not correct, 
  he will have another 3 chances to enter the password. If he cannot make it correctly in 3 times, he cannot login. 

  (2) Logout. This option will simply help user log out, change currentUser again to null. 
  
  (3) View all services in the website. This option will call the displayAllService() method, printing out all services in sorting order 
    (price from low to high, quantity from high to low)

  (4) Book Service. To book a service, one must log in as customer first. Then he will be asked to book a flight or a hotel. For both services, 
  there are two ways for users to book the service. One is by showing all the flights (or hotels) at once and let the user to select one of them. 
  Another is by entering the date and place first, then displaying the suitable services. Once the user select one, that service will be added to the book List of each Customer. 
  If you book a flight, you can also select a round trip 

  (5) Display the book list. This option require the user to log in as customer, then it will print out all services in the book list. 
  (6) View all users. To view all users, one should log in us an administrator. 
  (7) Add new service to website. This can be done only when user has logged in as administrator. Administrator can all flight or hotel by entering all variables that
    are needed to construct such object. 
  (8) Delete suspicious user. This method can only be selected if you log in as administrator. The program will print all users, 
    then the administrator can delete the one he wants to remove by entering the index of it. 
  (9) Quit. It will end the program and print out good bye message. 







  
