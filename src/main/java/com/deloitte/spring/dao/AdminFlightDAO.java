
package com.deloitte.spring.dao;

import com.deloitte.spring.dto.AdminJourneySummaryRowDTO;
import java.util.List;

public interface AdminFlightDAO {

void insertFlight(String flightNumber,
                 String source,
                 String destination,
                 String departureTime,
                 String arrivalTime,
                 int capacity,
                 double pricePerSeat);



List<AdminJourneySummaryRowDTO> findBookedJourneySummary(boolean upcoming);

int countBookedJourneySummary(boolean upcoming);

}

