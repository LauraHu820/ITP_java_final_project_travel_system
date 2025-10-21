package model;

/**
 * Class description: this enum class store every option in this website
 *
 * @author Laura Hu
 * ITP 265, Tea section
 * Email: cherryhu@usc.edu
 */

public enum Menu {
    LOGIN_CREATE("Customer Login or create new account"),
    LOG_OUT("Log out current user"),
    DISPLAY_ALL_SERVICE("View all services in the website"),
    BOOK_SERVICE("Book service (Flight or Hotel) (need to login as customer)"),
    VIEW_BOOKLIST("View all services in the booklist (need to login as customer)"),
    DISPLAY_ALL_USERS("View all users (need to login as administrator)"),
    ADD_SERVICE("Add new service to the website (need to login as administrator)"),
    DELETE_SUSPICIOUS_CUSTOMER("Remove the account of suspicious customer (need to login as administrator)"),
    QUIT("Quit");

    private String description;
    private Menu(String description){
        this.description = description;
    }

    public String getDiscription(){
        return this.description;
    }

    public static Menu getOption(int n) {
        return Menu.values()[n];
    }

    public static String getMenu() {
        String str = "*****\tAxpedia Menu\t*****";

        for(Menu m : Menu.values()){
            str += "\n" + (m.ordinal()) + ": " + m.getDiscription();
        }
        str +="\n**********************************************\n";
        return str;
    }
}
