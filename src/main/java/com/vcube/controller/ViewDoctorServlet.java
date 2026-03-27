package com.vcube.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;
import com.vcube.Dao.DAO;
import com.vcube.model.viewDoctor;

@WebServlet("/viewDoctors")
public class ViewDoctorServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        DAO d = new DAO();
        List<viewDoctor> doctors = d.getAllDoctors();

        request.setAttribute("doctors", doctors);
        request.getRequestDispatcher("viewDoctors.jsp")
               .forward(request, response);
    }
}
