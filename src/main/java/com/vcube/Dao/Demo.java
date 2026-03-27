package com.vcube.Dao;

import java.sql.Date;
import java.sql.Time;
import java.util.List;

import com.vcube.model.Doctor;
import com.vcube.model.Loginmodel;
import com.vcube.model.ViewAppointment;
import com.vcube.model.registermodel;
import com.vcube.model.viewDoctor;

public interface Demo {

	public boolean insertstatement(registermodel r);
	public String selectstatement(Loginmodel l);
	public String addDoctor(Doctor doctor);
    public List<viewDoctor> getAllDoctors();
    public List<ViewAppointment> getAppointmentsByDoctorName(String doctorName);
    public boolean isDoctorAvailable(int doctorId, Time selectedTime);
    public Time[] getDoctorAvailableTime(int doctorId);
   
    public ViewAppointment getAppointmentById(int id);
    public int getDoctorIdByAppointmentId(int appointmentId);
  
    public boolean updateAppointmentStatus(int appointmentId, String status);
    public ViewAppointment getAppointmentForDoctor(int appointmentId);
}
