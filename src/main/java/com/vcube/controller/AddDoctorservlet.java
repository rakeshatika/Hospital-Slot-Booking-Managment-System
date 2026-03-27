package com.vcube.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


import java.io.IOException;
import java.sql.Time;

import com.vcube.Dao.DAO;
import com.vcube.model.Doctor;


@WebServlet("/addDoctorservlet")
public class AddDoctorservlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        

        // 📥 Read form data
        String username = request.getParameter("username");
       
        String password = request.getParameter("password");
        String specialization = request.getParameter("specialization");

        Time availableFrom = Time.valueOf(request.getParameter("availableFrom") + ":00");
        Time availableTo = Time.valueOf(request.getParameter("availableTo") + ":00");

        // 🧑‍⚕️ Create Doctor object
        Doctor doctor = new Doctor();
        doctor.setUsername(username);
        
        doctor.setPassword(password);
        doctor.setSpecialization(specialization);
        doctor.setAvailableFrom(availableFrom);
        doctor.setAvailableTo(availableTo);
        doctor.setStatus("ACTIVE");

        // 💾 Insert into doctor table
        DAO dao = new DAO();
        String status = dao.addDoctor(doctor);

        if ("success".equals(status)) {
            response.sendRedirect("AddDoctor1.jsp");
        } else {
            response.sendRedirect("AddDoctor.jsp");
        }
    }
}