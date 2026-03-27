package com.vcube.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.Date;
import java.sql.Time;
import java.util.List;

import com.vcube.Dao.DAO;
import com.vcube.Dao.DAOpatient;
import com.vcube.model.Appointment;
import com.vcube.model.viewDoctor;

@WebServlet("/BookAppointmentServlet")
public class BookAppointmentServlet extends HttpServlet {

    // LOAD DOCTORS PAGE
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        DAO dao = new DAO();

        // Load doctors list
        List<viewDoctor> doctors = dao.getAllDoctors();

        // Check if error exists
        String error = request.getParameter("error");

        if ("time".equals(error)) {

            String from = request.getParameter("from");
            String to = request.getParameter("to");

            request.setAttribute(
                "msg",
                "Selected time is outside doctor's availability. Doctor available from "
                        + from + " to " + to
            );
        }

        request.setAttribute("doctors", doctors);

        request.getRequestDispatcher("bookAppointment.jsp")
               .forward(request, response);
    }


    // BOOK APPOINTMENT
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {

            int doctorId = Integer.parseInt(request.getParameter("doctorId"));
            int patientId = Integer.parseInt(request.getParameter("patientId"));

            Date date = Date.valueOf(request.getParameter("appointmentDate"));

            String timeStr = request.getParameter("appointmentTime");
            Time time = Time.valueOf(timeStr + ":00");

            DAO dao = new DAO();

            // Check doctor availability
            boolean isAvailable = dao.isDoctorAvailable(doctorId, time);

            if (!isAvailable) {

                // Get doctor available range
                Time[] range = dao.getDoctorAvailableTime(doctorId);

                String from = range[0].toString().substring(0,5);
                String to = range[1].toString().substring(0,5);

                response.sendRedirect(
                        "BookAppointmentServlet?error=time&from=" + from + "&to=" + to
                );
                return;
            }

            // Create appointment
            Appointment a = new Appointment();

            a.setDoctorId(doctorId);
            a.setPatientId(patientId);
            a.setAppointmentDate(date);
            a.setAppointmentTime(time);
            a.setStatus("BOOKED");

            DAOpatient dao1 = new DAOpatient();

            String status = dao1.bookAppointment(a);

            if ("success".equals(status)) {

                response.sendRedirect("appointmentSuccess.jsp");

            } else {

                response.sendRedirect("bookAppointment.jsp");
            }

        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("bookAppointment.jsp");
        }
    }
}