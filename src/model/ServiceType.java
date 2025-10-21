package model;

public enum ServiceType {
    FLIGHT, HOTEL, UNKNOWN;



    public static ServiceType getServiceType(String name) {
        ServiceType match = UNKNOWN;
        for(ServiceType s: ServiceType.values()) {
            if(s.name().equalsIgnoreCase(name)) {
                match = s;
            }
        }
        return  match;
    }
}
