package com.telran.cars.dto;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.Objects;

@SuppressWarnings("serial")
public class StatisticsData implements Serializable {
	private LocalDate fromDate;
	private LocalDate toDate;
	private int fromAge;
	private int toAge;
	
	public StatisticsData() {
		
	}

	public StatisticsData(LocalDate fromDate, LocalDate toDate, int fromAge, int toAge) {
		super();
		this.fromDate = fromDate;
		this.toDate = toDate;
		this.fromAge = fromAge;
		this.toAge = toAge;
	}
	
	

	public StatisticsData(LocalDate fromDate, LocalDate toDate) {
		super();
		this.fromDate = fromDate;
		this.toDate = toDate;
	}

	public LocalDate getFromDate() {
		return fromDate;
	}

	public void setFromDate(LocalDate fromDate) {
		this.fromDate = fromDate;
	}

	public LocalDate getToDate() {
		return toDate;
	}

	public void setToDate(LocalDate toDate) {
		this.toDate = toDate;
	}

	public int getFromAge() {
		return fromAge;
	}

	public void setFromAge(int fromAge) {
		this.fromAge = fromAge;
	}

	public int getToAge() {
		return toAge;
	}

	public void setToAge(int toAge) {
		this.toAge = toAge;
	}

	@Override
	public int hashCode() {
		return Objects.hash(fromAge, fromDate, toAge, toDate);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		StatisticsData other = (StatisticsData) obj;
		return fromAge == other.fromAge && Objects.equals(fromDate, other.fromDate) && toAge == other.toAge
				&& Objects.equals(toDate, other.toDate);
	}

	@Override
	public String toString() {
		return "StatisticsData [fromDate=" + fromDate + ", toDate=" + toDate + ", fromAge=" + fromAge + ", toAge="
				+ toAge + "]";
	}
	
}
