package com.telran.cars.dto;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.Objects;

@SuppressWarnings("serial")
public class ReturnCarData implements Serializable {
	private String regNumber;
	private long licenseId;
	private LocalDate returnDate;
	private int damages;
	private int tankPercent;

	public ReturnCarData() {

	}

	public ReturnCarData(String regNumber, long licenseId, LocalDate returnDate, int damages, int tankPercent) {

		this.regNumber = regNumber;
		this.licenseId = licenseId;
		this.returnDate = returnDate;
		this.damages = damages;
		this.tankPercent = tankPercent;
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

	public LocalDate getReturnDate() {
		return returnDate;
	}

	public void setReturnDate(LocalDate returnDate) {
		this.returnDate = returnDate;
	}

	public int getDamages() {
		return damages;
	}

	public void setDamages(int damages) {
		this.damages = damages;
	}

	public int getTankPercent() {
		return tankPercent;
	}

	public void setTankPercent(int tankPercent) {
		this.tankPercent = tankPercent;
	}

	@Override
	public int hashCode() {
		return Objects.hash(damages, licenseId, regNumber, returnDate, tankPercent);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		ReturnCarData other = (ReturnCarData) obj;
		return damages == other.damages && licenseId == other.licenseId && Objects.equals(regNumber, other.regNumber)
				&& Objects.equals(returnDate, other.returnDate) && tankPercent == other.tankPercent;
	}

	@Override
	public String toString() {
		return "ReturnCarData [regNumber=" + regNumber + ", licenseId=" + licenseId + ", returnDate=" + returnDate
				+ ", damages=" + damages + ", tankPercent=" + tankPercent + "]";
	}

}
