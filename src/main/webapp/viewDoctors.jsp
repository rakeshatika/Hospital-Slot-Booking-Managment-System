<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="com.vcube.model.viewDoctor" %>

<html>
<head>
    <title>View Doctors</title>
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

<h2>Doctors List</h2>

<table>
    <tr>
        <th>Doctor ID</th>
        <th>Name</th>
       
        <th>Specialization</th>
        <th>Available From</th>
        <th>Available To</th>
    </tr>

<%
    // Get doctors list from servlet
    List<viewDoctor> doctors = (List<viewDoctor>) request.getAttribute("doctors");

    if (doctors != null && !doctors.isEmpty()) {
        for (viewDoctor d : doctors) {
%>
    <tr>
        <td><%= d.getDoctorId() %></td>
        <td><%= d.getDoctorName() %></td>
        
        <td><%= d.getSpecialization() %></td>
        <td><%= d.getAvailableFrom() %></td>
        <td><%= d.getAvailableTo() %></td>
    </tr>
<%
        }
    } else {
%>
    <tr>
        <td colspan="6">No doctors found</td>
    </tr>
<%
    }
%>

</table>

<br>
<a href="admin-dashboard.jsp">Back to Admin Home</a>

</body>
</html>