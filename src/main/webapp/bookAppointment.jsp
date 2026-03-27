<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="com.vcube.model.viewDoctor" %>
<%@ page import="java.time.LocalDate" %>

<!DOCTYPE html>
<html>
<head>
    <title>Book Appointment</title>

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
            width: 450px;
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
            font-weight: bold;
            color: #34495e;
            display: block;
            margin-top: 12px;
        }

        input, select {
            width: 100%;
            padding: 10px;
            margin-top: 6px;
            border-radius: 5px;
            border: 1px solid #ccc;
            font-size: 14px;
        }

        input:focus, select:focus {
            outline: none;
            border-color: #4facfe;
        }

        button {
            width: 100%;
            padding: 12px;
            margin-top: 25px;
            background: #28a745;
            border: none;
            border-radius: 6px;
            color: white;
            font-size: 16px;
            font-weight: bold;
            cursor: pointer;
            transition: background 0.3s, transform 0.2s;
        }

        button:hover {
            background: #1e7e34;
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

        .back {
            display: block;
            margin-top: 20px;
            text-align: center;
            text-decoration: none;
            color: #007bff;
            font-weight: bold;
        }

        .back:hover {
            text-decoration: underline;
        }
    </style>
</head>

<body>

<div class="container">

<h2>Book Appointment</h2>

<%
    // Today's date for min attribute
    LocalDate today = LocalDate.now();
%>

<form action="BookAppointmentServlet" method="post">

    <label>Patient ID</label>
    <input type="text" name="patientId" required>

    <label>Select Doctor</label>
    <select name="doctorId" required>
        <option value="">Select Doctor</option>

        <%
            List<viewDoctor> doctors =
                (List<viewDoctor>) request.getAttribute("doctors");

            if (doctors != null && !doctors.isEmpty()) {
                for (viewDoctor d : doctors) {
        %>
            <option value="<%= d.getDoctorId() %>">
                <%= d.getDoctorName() %> - <%= d.getSpecialization() %>
            </option>
        <%
                }
            }
        %>
    </select>

    <label>Date</label>
    <input type="date"
           name="appointmentDate"
           min="<%= today %>"
           required>

    <label>Time</label>
    <input type="time" name="appointmentTime" required>

    <button type="submit">Book Appointment</button>

</form>

<% if (request.getAttribute("msg") != null) { %>
    <p style="color:red; font-weight:bold;">
        <%= request.getAttribute("msg") %>
    </p>
<% } %>
<a href="patient-dashboard.jsp" class="back">← Back to Home</a>

</div>

</body>
</html>