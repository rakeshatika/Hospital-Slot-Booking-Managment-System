<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="com.vcube.model.ViewAppointment" %>

<%
    ViewAppointment a = (ViewAppointment) request.getAttribute("appointment");

    if (a == null) {
%>
        <h3>No appointment found</h3>
        <a href="ViewAppointmentServlet">Back</a>
<%
        return;
    }
%>

<!DOCTYPE html>
<html>
<head>
    <title>Update Appointment Status</title>
    <style>
        body {
            font-family: Arial;
            background: #f4f6f8;
        }
        .box {
            width: 400px;
            margin: 60px auto;
            background: white;
            padding: 20px;
            border-radius: 8px;
        }
        label {
            display: block;
            margin-top: 12px;
            font-weight: bold;
        }
        input, select {
            width: 100%;
            padding: 6px;
            margin-top: 4px;
        }
        button {
            margin-top: 15px;
            padding: 8px;
            width: 100%;
            background: #007bff;
            color: white;
            border: none;
        }
        a {
            display: block;
            margin-top: 12px;
            text-align: center;
            text-decoration: none;
        }
    </style>
</head>
<body>

<div class="box">
    <h2>Update Appointment</h2>

    <form action="DoctorUpdateServlet" method="post">

        <input type="hidden" name="id" value="<%= a.getAppointmentId() %>">

        <label>Patient Name</label>
      <input type="text" value="<%= a.getpatientName() %>" >

        <label>Date</label>
        <input type="text" value="<%= a.getAppointmentDate() %>" >

        <label>Time</label>
        <input type="text" value="<%= a.getAppointmentTime() %>" >

        <label>Status</label>
        <select name="status" >
            <option value="BOOKED" 
                <%= "BOOKED".equalsIgnoreCase(a.getStatus()) ? "selected" : "" %>>
                BOOKED
            </option>
            <option value="APPROVED" 
                <%= "APPROVED".equalsIgnoreCase(a.getStatus()) ? "selected" : "" %>>
                APPROVED
            </option>
            <option value="COMPLETED" 
                <%= "COMPLETED".equalsIgnoreCase(a.getStatus()) ? "selected" : "" %>>
                COMPLETED
            </option>
            <option value="CANCELLED" 
                <%= "CANCELLED".equalsIgnoreCase(a.getStatus()) ? "selected" : "" %>>
                CANCELLED
            </option>
        </select>

        <button type="submit">Update Status</button>
    </form>

    <a href="ViewAppointmentServlet">Back to Appointments</a>
</div>

</body>
</html>
