/**
 * this is the user class which is the parent class for customer and administrator, it has function to add service to list
 * Laura Hu
 * ITP 265, tea section
 * cherryhu@usc.edu
 *
 */package model.UserPackage;

public class User {
    private String userName;
    private String password;
    private String userID;

    public User(String userName, String password, String userID) {
        this.userName = userName;
        this.password = password;
        this.userID = userID;
    }

    public String getUserName() {
        return userName;
    }

    public String getUserID() {
        return userID;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public boolean checkPassword(String passwordAttempt){
        return this.password.equals(passwordAttempt);
    }

    public boolean updatePassword(String enterPassword, String newPassword){
        boolean match = false;
        if(this.password.equals(enterPassword)) {
            this.password = newPassword;
            match = true;
        }
        return match;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        User user = (User) o;

        return password.equals(user.password) && userName.equalsIgnoreCase(user.userName) && userID.equals(user.userID);
    }

    @Override
    public int hashCode() {
        int result = userName.toLowerCase().hashCode();
        result = 31 * result + password.hashCode();
        result = 31 * result + userID.hashCode();
        return result;
    }

    public String toString() {
        return "name = " + getUserName() + ", user ID = " + getUserID();
    }

}
