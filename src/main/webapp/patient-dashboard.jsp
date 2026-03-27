<%@ page language="java" contentType="text/html; charset=UTF-8" %>
<%
String role = (String) session.getAttribute("role");

if (session.getAttribute("username") == null ||
    !"PATIENT".equalsIgnoreCase(role)) {

    response.sendRedirect("Login.jsp");
    return;
}
%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Patient Dashboard</title>

<style>
    body {
        font-family: Arial, sans-serif;
        background: linear-gradient(to right, #74ebd5, #9face6);
        margin: 0;
        min-height: 100vh;
        display: flex;
        justify-content: center;
        align-items: center;
    }

    .container {
        background: #ffffff;
        padding: 30px 40px;
        width: 420px;
        border-radius: 12px;
        box-shadow: 0 6px 15px rgba(0,0,0,0.25);
        text-align: center;
    }

    h2 {
        margin-bottom: 25px;
        color: #2c3e50;
    }

    .welcome {
        font-size: 18px;
        margin-bottom: 20px;
        color: #34495e;
    }

    a {
        display: block;
        padding: 12px;
        margin: 12px 0;
        background-color: #28a745;
        color: white;
        text-decoration: none;
        border-radius: 6px;
        font-weight: bold;
        transition: transform 0.2s, background-color 0.3s;
    }

    a:hover {
        background-color: #1e7e34;
        transform: scale(1.02);
    }

    .logout {
        background-color: #dc3545;
    }

    .logout:hover {
        background-color: #bd2130;
    }
</style>
</head>

<body>

<div class="container">
    <h2>Patient Dashboard</h2>

    <div class="welcome">
        Welcome, <strong><%= session.getAttribute("username") %></strong>
    </div>

    <a href="BookAppointmentServlet">Book Appointment</a>
    <a href="ViewMyAppointmentsServlet">My Appointments</a>
    <a href="Logout" class="logout">Logout</a>
</div>

</body>
</html>