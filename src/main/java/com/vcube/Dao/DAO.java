package com.vcube.Dao;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Time;
import java.util.ArrayList;
import java.util.List;

import com.vcube.connection.Comconnection;
import com.vcube.model.Doctor;
import com.vcube.model.Loginmodel;
import com.vcube.model.ViewAppointment;
import com.vcube.model.registermodel;
import com.vcube.model.viewDoctor;

public class DAO {

	public boolean insertstatement(registermodel r) {
		try {
			Connection x = Comconnection.getconnection();
			System.out.println("Conncection established");
			PreparedStatement ps = x
					.prepareStatement("INSERT INTO patient(username,password,email) VALUES(?, ?, ?)");
			System.out.println("preparedstatement");
			ps.setString(1, r.getUsername());
			ps.setString(2, r.getPassword());
			ps.setString(3, r.getEmail()); 

			int rows = ps.executeUpdate();
			System.out.println("Rows inserted =" + rows);

			if (rows > 0) {
				return true;
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return false;

	}

	public String selectstatement(Loginmodel lm) {

		try {
			Connection c = Comconnection.getconnection();
			PreparedStatement ps = c.prepareStatement("SELECT admin_id FROM admin WHERE username=? AND password=?");
			ps.setString(1, lm.getUsername());
			ps.setString(2, lm.getPassword());

			ResultSet rs = ps.executeQuery();
			if (rs.next()) {
				lm.setUserid(rs.getInt("admin_id"));
				return "ADMIN";
			}

			ps = c.prepareStatement("SELECT doctor_id FROM doctor WHERE username=? AND password=?");
			ps.setString(1, lm.getUsername());
			ps.setString(2, lm.getPassword());

			rs = ps.executeQuery();
			if (rs.next()) {
				lm.setUserid(rs.getInt("doctor_id"));
				return "DOCTOR";
			}

			ps = c.prepareStatement("SELECT patient_id FROM patient WHERE username=? AND password=?");
			ps.setString(1, lm.getUsername());
			ps.setString(2, lm.getPassword());

			rs = ps.executeQuery();
			if (rs.next()) {
				lm.setUserid(rs.getInt("patient_id"));
				return "PATIENT";
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return null;
	}

	public String addDoctor(Doctor doctor) {

		String status = "fail";

		try {
			Connection c = Comconnection.getconnection();

			PreparedStatement ps = c.prepareStatement(
					"INSERT INTO doctor (username, specialization, password, available_from, available_to) "
							+ "VALUES (?, ?, ?, ?, ?)");

			ps.setString(1, doctor.getUsername());
			ps.setString(2, doctor.getSpecialization());
			ps.setString(3, doctor.getPassword());
			ps.setTime(4, doctor.getAvailableFrom());
			ps.setTime(5, doctor.getAvailableTo());

			if (ps.executeUpdate() > 0) {
				status = "success";
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return status;
	}

	public List<viewDoctor> getAllDoctors() {

		List<viewDoctor> list = new ArrayList<>();

		try {
			Connection c = Comconnection.getconnection();
			PreparedStatement ps = c
					.prepareStatement("SELECT doctor_id, username, specialization, available_from, available_to "
							+ "FROM doctor WHERE status='ACTIVE'");

			ResultSet rs = ps.executeQuery();

			while (rs.next()) {
				viewDoctor d = new viewDoctor();
				d.setDoctorId(rs.getInt("doctor_id"));
				d.setDoctorName(rs.getString("username"));
				d.setSpecialization(rs.getString("specialization"));
				d.setAvailableFrom(rs.getTime("available_from"));
				d.setAvailableTo(rs.getTime("available_to"));
				list.add(d);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return list;
	}

	
		public boolean isDoctorAvailable(int doctorId, Time selectedTime) {

		    try (Connection c = Comconnection.getconnection();
		         PreparedStatement ps = c.prepareStatement(
		            "SELECT available_from, available_to FROM doctor WHERE doctor_id=?")) {

		        ps.setInt(1, doctorId);
		        ResultSet rs = ps.executeQuery();

		        if (rs.next()) {
		            Time from = rs.getTime("available_from");
		            Time to = rs.getTime("available_to");

		            return selectedTime.compareTo(from) >= 0 &&
		                   selectedTime.compareTo(to) <= 0;
		        }

		    } catch (Exception e) {
		        e.printStackTrace();
		    }

		    return false;
		}

	public List<ViewAppointment> getAppointmentsByDoctorId(int doctorid) {

		List<ViewAppointment> list = new ArrayList<>();

		try {
			Connection c = Comconnection.getconnection();

			PreparedStatement ps = c.prepareStatement("SELECT a.appointment_id,p.patient_id , p.username AS patient_name, "
					+ "a.appointment_date, a.appointment_time, a.status " + "FROM appointment a "
					+ "JOIN patient p ON a.patient_id = p.patient_id " + "WHERE a.doctor_id=?");

			ps.setInt(1, doctorid);
			ResultSet rs = ps.executeQuery();

			while (rs.next()) {
				ViewAppointment v = new ViewAppointment();
				v.setAppointmentId(rs.getInt("appointment_id"));
				 v.setpatientName(rs.getString("patient_name")); 
				 v.setPatientId(rs.getInt("patient_id"));
				v.setAppointmentDate(rs.getDate("appointment_date"));
				v.setAppointmentTime(rs.getTime("appointment_time"));
				v.setStatus(rs.getString("status"));
				list.add(v);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return list;
	}

	public boolean updateAppointment(int appointmentId, Date date, Time time) {

		try {
			Connection c = Comconnection.getconnection();

			PreparedStatement ps = c.prepareStatement(
					"UPDATE appointment SET appointment_date=?, appointment_time=? WHERE appointment_id=?");

			ps.setDate(1, date);
			ps.setTime(2, time);
			ps.setInt(3, appointmentId);

			return ps.executeUpdate() > 0;

		} catch (Exception e) {
			e.printStackTrace();
		}

		return false;
	}

	
	public boolean updateAppointmentStatus(int appointmentId, String status) {

	    try (Connection c = Comconnection.getconnection();
	         PreparedStatement ps = c.prepareStatement(
	             "UPDATE appointment SET status=? WHERE appointment_id=?")) {

	        ps.setString(1, status);
	        ps.setInt(2, appointmentId);

	        return ps.executeUpdate() > 0;

	    } catch (Exception e) {
	        e.printStackTrace();
	    }

	    return false;
	}
	
	public String getAppointmentStatus(int appointmentId) {

	    try (Connection c = Comconnection.getconnection();
	         PreparedStatement ps = c.prepareStatement(
	             "SELECT status FROM appointment WHERE appointment_id=?")) {

	        ps.setInt(1, appointmentId);
	        ResultSet rs = ps.executeQuery();

	        if (rs.next()) {
	            return rs.getString("status");
	        }

	    } catch (Exception e) {
	        e.printStackTrace();
	    }

	    return null;
	}
	public ViewAppointment getAppointmentById(int appointmentId) {

	    ViewAppointment v = null;

	    try (Connection c = Comconnection.getconnection();
	         PreparedStatement ps = c.prepareStatement(
	            "SELECT a.appointment_id, p.username AS patient_name, " +
	            "a.appointment_date, a.appointment_time, a.status " +
	            "FROM appointment a " +
	            "JOIN patient p ON a.patient_id = p.patient_id " +
	            "WHERE a.appointment_id=?")) {

	        ps.setInt(1, appointmentId);
	        ResultSet rs = ps.executeQuery();

	        if (rs.next()) {
	            v = new ViewAppointment();
	            v.setAppointmentId(rs.getInt("appointment_id"));
	            v.setpatientName(rs.getString("patient_name"));
	            v.setAppointmentDate(rs.getDate("appointment_date"));
	            v.setAppointmentTime(rs.getTime("appointment_time"));
	            v.setStatus(rs.getString("status"));
	        }

	    } catch (Exception e) {
	        e.printStackTrace();
	    }

	    return v;
	}

	public boolean isAppointmentBelongsToDoctor(int appointmentId, int doctorId) {

		try {
			Connection c = Comconnection.getconnection();

			PreparedStatement ps = c
					.prepareStatement("SELECT 1 FROM appointment WHERE appointment_id=? AND doctor_id=?");

			ps.setInt(1, appointmentId);
			ps.setInt(2, doctorId);

			ResultSet rs = ps.executeQuery();
			return rs.next();

		} catch (Exception e) {
			e.printStackTrace();
		}

		return false;
	}

	public Time[] getDoctorAvailableTime(int doctorId) {

		Time[] range = new Time[2];

		try {
			Connection c = Comconnection.getconnection();
			PreparedStatement ps = c
					.prepareStatement("SELECT available_from, available_to FROM doctor WHERE doctor_id=?");

			ps.setInt(1, doctorId);
			ResultSet rs = ps.executeQuery();

			if (rs.next()) {
				range[0] = rs.getTime("available_from"); // from time
				range[1] = rs.getTime("available_to"); // to time
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return range;
	}
	public int getDoctorIdByAppointmentId(int appointmentId) {

	    int doctorId = -1;

	    try (Connection c = Comconnection.getconnection();
	         PreparedStatement ps = c.prepareStatement(
	             "SELECT doctor_id FROM appointment WHERE appointment_id=?")) {

	        ps.setInt(1, appointmentId);
	        ResultSet rs = ps.executeQuery();

	        if (rs.next()) {
	            doctorId = rs.getInt("doctor_id");
	        }

	    } catch (Exception e) {
	        e.printStackTrace();
	    }

	    return doctorId;
	}
	
}