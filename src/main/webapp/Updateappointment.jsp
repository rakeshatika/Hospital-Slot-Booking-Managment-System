<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="com.vcube.model.ViewAppointment" %>

<%
ViewAppointment a = (ViewAppointment) request.getAttribute("appointment");
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Update Appointment</title>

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
        width: 420px;
        padding: 30px 35px;
        border-radius: 12px;
        box-shadow: 0 6px 15px rgba(0,0,0,0.25);
    }

    h2 {
        text-align: center;
        margin-bottom: 25px;
        color: #2c3e50;
    }

    label {
        display: block;
        margin-top: 12px;
        font-weight: bold;
        color: #34495e;
    }

    input {
        width: 100%;
        padding: 10px;
        margin-top: 6px;
        border-radius: 5px;
        border: 1px solid #ccc;
        font-size: 14px;
    }

    input:focus {
        outline: none;
        border-color: #4facfe;
    }

    button {
        width: 100%;
        padding: 12px;
        margin-top: 20px;
        background: #007bff;
        border: none;
        border-radius: 6px;
        color: white;
        font-size: 16px;
        font-weight: bold;
        cursor: pointer;
        transition: background 0.3s, transform 0.2s;
    }

    button:hover {
        background: #0056b3;
        transform: scale(1.02);
    }

    .error {
        margin-top: 15px;
        background: #f8d7da;
        color: #721c24;
        padding: 10px;
        border-radius: 5px;
        text-align: center;
        font-size: 14px;
    }

    .cancel {
        display: block;
        text-align: center;
        margin-top: 18px;
        text-decoration: none;
        color: #dc3545;
        font-weight: bold;
    }

    .cancel:hover {
        text-decoration: underline;
    }
</style>
</head>

<body>

<div class="container">

<h2>Update Appointment</h2>

<form action="UpdateAppointment" method="post">

    <input type="hidden" name="id" value="<%= a.getAppointmentId() %>">

    <label>Date</label>
    <input type="date" name="date"
           value="<%= a.getAppointmentDate() %>"
           required>

    <label>Time</label>
    <input type="time" name="time"
           value="<%= a.getAppointmentTime().toString().substring(0,5) %>"
           required>

    <button type="submit">Update Appointment</button>
</form>

<%
String error = request.getParameter("error");
String from = request.getParameter("from");
String to = request.getParameter("to");

if ("time".equals(error) && from != null && to != null) {
%>
    <div class="error">
        Selected time is outside doctor’s available hours.<br>
        Please select a time between <strong><%= from %></strong> and <strong><%= to %></strong>.
    </div>
<%
}
%>

<a href="ViewMyAppointmentsServlet" class="cancel">← Cancel & Go Back</a>

</div>

</body>
</html>