package model.UserPackage;

import model.Service;
import java.util.*;

/**
 * this is the administrator class extends from user, it has the right to delete user or add service
 * Laura Hu
 * ITP 265, tea section
 * cherryhu@usc.edu
 */
public class Administrator extends User {
    private int salary;

    public Administrator(String userName, String password, String userID, int salary) {
        super(userName, password, userID);
        this.salary = salary;
    }

    public int getSalary() {
        return salary;
    }

    /**
     * admin has the right to add new service to the existing service list of the website
     * @param s: service s to add
     */
    public void addService(Service s, List<Service> serviceList){
        for (Service service : serviceList){
            if (service.equals(s)){
                service.setQuantity(service.getQuantity() + s.getQuantity());
            }
            else {
                serviceList.add(s);
            }
        }
    }

    public String toString() {
        return "Administrator " + super.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;

        Administrator admin = (Administrator) o;

        return salary == admin.salary;
    }

    @Override
    public int hashCode() {
        int result = super.hashCode();
        result = 31 * result + salary;
        return result;
    }

}
