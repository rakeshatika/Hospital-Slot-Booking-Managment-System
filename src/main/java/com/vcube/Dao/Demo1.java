package com.vcube.Dao;

import java.sql.Date;
import java.sql.Time;
import java.util.List;

import com.vcube.model.Appointment;
import com.vcube.model.ViewAppointment;

public interface Demo1 {
	 public  List<ViewAppointment> getAppointmentsByPatient(String patientName);
	 public String bookAppointment(Appointment a);
	 public boolean updateAppointment(int id, Date date, Time time);
	 public boolean cancelAppointment(int appointmentId);
}
