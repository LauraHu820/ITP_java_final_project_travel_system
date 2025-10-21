package model.UserPackage;

import model.ServiceType;

public enum UserType {
    CUSTOMER, ADMINISTRATOR, UNKNOWN;

    public static UserType getUserType(String name) {
        UserType match = UNKNOWN;
        for(UserType u: UserType.values()) {
            if(u.name().equalsIgnoreCase(name)) {
                match = u;
            }
        }
        return  match;
    }
}
