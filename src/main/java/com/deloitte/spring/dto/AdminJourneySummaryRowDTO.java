
package com.deloitte.spring.dto;

import java.sql.Date;

/**
 * DTO representing an admin-facing summary of bookings aggregated by flight and journey date.
 *
 * <p>Typically used for reporting dashboards and list views, this row captures the flight number,
 * journey date, total passengers and bookings, total revenue, and a derived "days until journey"
 * value for sorting and highlighting upcoming vs. completed journeys.</p>
 *
 * <p>Fields:
 * flightNumber, journeyDate, totalPassengers, totalBookings, totalRevenue, daysUntilJourney.</p>
 */
public class AdminJourneySummaryRowDTO {

  private String flightNumber;
  private Date journeyDate;
  private int totalPassengers;
  private int totalBookings;
  private double totalRevenue;
  private int daysUntilJourney;

  public String getFlightNumber() { return flightNumber; }
  public void setFlightNumber(String flightNumber) { this.flightNumber = flightNumber; }

  public Date getJourneyDate() { return journeyDate; }
  public void setJourneyDate(Date journeyDate) { this.journeyDate = journeyDate; }

  public int getTotalPassengers() { return totalPassengers; }
  public void setTotalPassengers(int totalPassengers) { this.totalPassengers = totalPassengers; }

  public int getTotalBookings() { return totalBookings; }
  public void setTotalBookings(int totalBookings) { this.totalBookings = totalBookings; }

  public double getTotalRevenue() { return totalRevenue; }
  public void setTotalRevenue(double totalRevenue) { this.totalRevenue = totalRevenue; }

  public int getDaysUntilJourney() { return daysUntilJourney; }
  public void setDaysUntilJourney(int daysUntilJourney) { this.daysUntilJourney = daysUntilJourney; }
}
