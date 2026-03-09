
package com.deloitte.spring.service;

import com.deloitte.spring.dto.AdminJourneySummaryRowDTO;
import com.deloitte.spring.web.form.AddFlightForm;
import java.util.List;

public interface AdminFlightService {
void createFlight(AddFlightForm f);

// For Upcoming/Completed tabs summary (passengers/bookings/revenue/days)
List<AdminJourneySummaryRowDTO> getBookedJourneys(String tab);
int countBookedJourneys(String tab);
}
