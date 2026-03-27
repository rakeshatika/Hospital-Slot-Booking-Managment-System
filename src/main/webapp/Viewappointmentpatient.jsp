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
button {
    padding: 5px 10px;
}
</style>
</head>
<body>

<h2>My Appointments</h2>

<table>
<tr>
    <th>AppointmentID</th>
    <th>DoctorName</th>
    <th>Date</th>
    <th>Time</th>
    <th>Status</th>
    <th>Actions</th>
</tr>

<%
List<ViewAppointment> list =
    (List<ViewAppointment>) request.getAttribute("appointments");

if (list != null && !list.isEmpty()) {
    for (ViewAppointment a : list) {
%>
<tr>
    <td><%= a.getAppointmentId() %></td>
    <td><%= a.getDoctorName() %></td>
    <td><%= a.getAppointmentDate() %></td>
    <td><%= a.getAppointmentTime() %></td>
    <td><%= a.getStatus() %></td>

    <td>
    <% if ("BOOKED".equalsIgnoreCase(a.getStatus())) { %>

        <!-- UPDATE -->
        <form action="UpdateAppointment" method="get" style="display:inline;">
            <input type="hidden" name="id" value="<%= a.getAppointmentId() %>">
            <button type="submit">Update</button>
        </form>

        <!-- CANCEL -->
        <form action="CancelAppointmentServlet" method="post" style="display:inline;"
              onsubmit="return confirm('Are you sure you want to cancel?');">
            <input type="hidden" name="id" value="<%= a.getAppointmentId() %>">
            <button type="submit">Cancel</button>
        </form>

    <% } else { %>
        N/A
    <% } %>
    </td>
</tr>
<%
    }
} else {
%>
<tr>
    <td colspan="6">No appointments found</td>
</tr>
<%
}
%>

</table>

<br>
<a href="patient-dashboard.jsp">Back to Home</a>

</body>
</html>
