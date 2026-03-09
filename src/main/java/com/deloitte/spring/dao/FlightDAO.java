
package com.deloitte.spring.dao;

import com.deloitte.spring.model.Flight;
import java.util.List;

public interface FlightDAO {
  List<Flight> search(String source, String destination);
  Flight findById(Long flightId);
}
