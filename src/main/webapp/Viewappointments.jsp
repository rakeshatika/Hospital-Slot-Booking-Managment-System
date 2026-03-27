<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="com.vcube.model.ViewAppointment" %>

<!DOCTYPE html>
<html>
<head>
<title>My Appointments</title>
<style>
table {
    width: 100%;
    border-collapse: collapse;
}
th, td {
    border: 1px solid #ccc;
    padding: 8px;
    text-align: center;
}
th {
    background-color: #f4f4f4;
}
</style>
</head>
<body>

<h2> Appointments List</h2>

<table>
<tr>
    <th>ID</th>
    <th>Patient</th>
    <th>Date</th>
    <th>Time</th>
    <th>Status</th>
    <th>Action</th>
</tr>

<%
List<ViewAppointment> list =
    (List<ViewAppointment>) request.getAttribute("appointments");

for (ViewAppointment a : list) {
%>
<tr>
    <td><%= a.getAppointmentId() %></td>
   <td><%= a.getPatientId()%></td>
    <td><%= a.getAppointmentDate() %></td>
    <td><%= a.getAppointmentTime() %></td>
    <td><%= a.getStatus() %></td>

    <td>
        <form action="DoctorUpdateServlet" method="get">
            <input type="hidden" name="id" value="<%= a.getAppointmentId() %>">
            <button type="submit">Update Status</button>
        </form>
    </td>
</tr>
<%
}
%>
</table>

<br>
<a href="doctor-dashboard.jsp">Back to Home</a>

</body>
</html>
