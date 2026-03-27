package com.vcube.model;

import java.sql.Time;

public class viewDoctor {
	
	private int doctorId;
    private int userId;
    private String doctorName;
    private String email;
	private String specialization;
    private Time availableFrom;
	private Time availableTo;

	public int getDoctorId() {
		return doctorId;
	}

	public void setDoctorId(int doctorId) {
		this.doctorId = doctorId;
	}

	public int getUserId() {
		return userId;
	}

	public void setUserId(int userId) {
		this.userId = userId;
	}

	public String getDoctorName() {
		return doctorName;
	}

	public void setDoctorName(String doctorName) {
		this.doctorName = doctorName;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getSpecialization() {
		return specialization;
	}

	public void setSpecialization(String specialization) {
		this.specialization = specialization;
	}

	public Time getAvailableFrom() {
		return availableFrom;
	}

	public void setAvailableFrom(Time availableFrom) {
		this.availableFrom = availableFrom;
	}

	public Time getAvailableTo() {
		return availableTo;
	}

	public void setAvailableTo(Time availableTo) {
		this.availableTo = availableTo;
	}
	 @Override
		public String toString() {
			return "Doctorview [doctorId=" + doctorId + ", userId=" + userId + ", doctorName=" + doctorName + ", email="
					+ email + ", specialization=" + specialization + ", availableFrom=" + availableFrom + ", availableTo="
					+ availableTo + "]";
		}
}
