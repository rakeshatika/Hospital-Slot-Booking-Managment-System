package com.vcube.model;

import java.sql.Time;

public class Doctor {

    private int doctorId;
    private String username;
    private String specialization;
    private String password;
    private Time availableFrom;
    private Time availableTo;
    private String status;

    // getters and setters

    public int getDoctorId() {
        return doctorId;
    }

    public void setDoctorId(int doctorId) {
        this.doctorId = doctorId;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }


    public String getSpecialization() {
        return specialization;
    }

    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }

    public String getPassword() {
        return password;
    }
 
    public void setPassword(String password) {
        this.password = password;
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

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "Doctor [doctorId=" + doctorId + ", username=" + username +
              
               ", specialization=" + specialization +
               ", availableFrom=" + availableFrom +
               ", availableTo=" + availableTo +
               ", status=" + status + "]";
    }
}