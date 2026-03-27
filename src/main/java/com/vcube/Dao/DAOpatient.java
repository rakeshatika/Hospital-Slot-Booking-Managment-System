package com.vcube.Dao;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Time;
import java.util.ArrayList;
import java.util.List;

import com.vcube.connection.Comconnection;
import com.vcube.model.Appointment;
import com.vcube.model.ViewAppointment;

public class DAOpatient {

    // 1️⃣ BOOK APPOINTMENT
    public String bookAppointment(Appointment a) {

        String status = "fail";

        try {
            Connection c = Comconnection.getconnection();

            String sql = "INSERT INTO appointment " +
                         "(doctor_id, patient_id, appointment_date, appointment_time, status) " +
                         "VALUES (?, ?, ?, ?, ?)";

            PreparedStatement ps = c.prepareStatement(sql);
            ps.setInt(1, a.getDoctorId());
            ps.setInt(2,a.getPatientId());
            ps.setDate(3, a.getAppointmentDate());
            ps.setTime(4, a.getAppointmentTime());
            ps.setString(5, a.getStatus());

            int n = ps.executeUpdate();
            if (n > 0) {
                status = "success";
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return status;
    }

    //  VIEW APPOINTMENTS BY PATIENT ID
    public List<ViewAppointment> getAppointmentsByPatient(int patientid) {

        List<ViewAppointment> list = new ArrayList<>();

        try {
            Connection c =Comconnection.getconnection();

            String sql =
                "SELECT a.appointment_id, d.username AS doctor_name, " +
                "a.appointment_date, a.appointment_time, a.status " +
                "FROM appointment a " +
                "JOIN doctor d ON a.doctor_id = d.doctor_id " +
                "WHERE a.patient_id = ?";

            PreparedStatement ps = c.prepareStatement(sql);
            ps.setInt(1, patientid);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                ViewAppointment v = new ViewAppointment();
                v.setAppointmentId(rs.getInt("appointment_id"));
                v.setDoctorName(rs.getString("doctor_name"));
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

    // 3️⃣ CANCEL APPOINTMENT
    public boolean cancelAppointment(int appointmentId) {

        boolean status = false;

        try {
            Connection c =  Comconnection.getconnection();

            PreparedStatement ps = c.prepareStatement(
                "UPDATE appointment SET status='CANCELLED' WHERE appointment_id=?"
            );

            ps.setInt(1, appointmentId);
            int n = ps.executeUpdate();

            if (n > 0) {
                status = true;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return status;
    }

    // 4️⃣ UPDATE APPOINTMENT DATE & TIME
    public boolean updateAppointment(int appointmentId, Date date, Time time) {

        boolean status = false;

        try {
            Connection c = Comconnection.getconnection();

            PreparedStatement ps = c.prepareStatement(
                "UPDATE appointment SET appointment_date=?, appointment_time=? WHERE appointment_id=?"
            );

            ps.setDate(1, date);
            ps.setTime(2, time);
            ps.setInt(3, appointmentId);

            int n = ps.executeUpdate();
            if (n > 0) {
                status = true;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return status;
    }
}