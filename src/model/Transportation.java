package model;

import java.time.LocalDate;

public interface Transportation {
    public boolean checkSuitable(String departurePlace, String arrivalPlace, LocalDate dateDeparture);
    public boolean checkRoundTrip(String comeDeparturePlace, String comeArrivalPlace, LocalDate dateReturn);

}
