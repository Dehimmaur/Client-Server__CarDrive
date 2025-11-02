package com.telran.cars.dto;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.Objects;

@SuppressWarnings("serial")
public class RentCarData implements Serializable {
	private String regNumber;
	private long licenseId;
	private LocalDate rentDate;
	private int rentDays;
	
	public RentCarData() {
	
	}

	public RentCarData(String regNumber, long licenseId, LocalDate rentDate, int rentDays) {
		
		this.regNumber = regNumber;
		this.licenseId = licenseId;
		this.rentDate = rentDate;
		this.rentDays = rentDays;
	}

	public String getRegNumber() {
		return regNumber;
	}

	public void setRegNumber(String regNumber) {
		this.regNumber = regNumber;
	}

	public long getLicenseId() {
		return licenseId;
	}

	public void setLicenseId(long licenseId) {
		this.licenseId = licenseId;
	}

	public LocalDate getRentDate() {
		return rentDate;
	}

	public void setRentDate(LocalDate rentDate) {
		this.rentDate = rentDate;
	}

	public int getRentDays() {
		return rentDays;
	}

	public void setRentDays(int rentDays) {
		this.rentDays = rentDays;
	}

	@Override
	public int hashCode() {
		return Objects.hash(licenseId, regNumber, rentDate, rentDays);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		RentCarData other = (RentCarData) obj;
		return licenseId == other.licenseId && Objects.equals(regNumber, other.regNumber)
				&& Objects.equals(rentDate, other.rentDate) && rentDays == other.rentDays;
	}

	@Override
	public String toString() {
		return "RentCarData [regNumber=" + regNumber + ", licenseId=" + licenseId + ", rentDate=" + rentDate
				+ ", rentDays=" + rentDays + "]";
	}
	
	
}
