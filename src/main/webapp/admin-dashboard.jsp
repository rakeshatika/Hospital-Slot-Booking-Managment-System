<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Admin Page</title>

<style>
    body {
        font-family: Arial, sans-serif;
        background: linear-gradient(to right, #4facfe, #00f2fe);
        margin: 0;
        height: 100vh;
        display: flex;
        justify-content: center;
        align-items: center;
    }

    .admin-container {
        background-color: #ffffff;
        padding: 30px 40px;
        border-radius: 10px;
        box-shadow: 0 4px 10px rgba(0,0,0,0.2);
        text-align: center;
        width: 300px;
    }

    h2 {
        margin-bottom: 25px;
        color: #333;
    }

    a {
        display: block;
        text-decoration: none;
        margin: 12px 0;
        padding: 10px;
        background-color: #4facfe;
        color: white;
        border-radius: 5px;
        font-weight: bold;
        transition: background-color 0.3s;
    }

    a:hover {
        background-color: #00c6ff;
    }

    .logout {
        background-color: #ff4d4d;
    }

    .logout:hover {
        background-color: #e60000;
    }
</style>
</head>

<body>
    <div class="admin-container">
        <h2>Welcome Admin</h2>

        <a href="AddDoctor.jsp">Add Doctor</a>
        <a href="viewDoctors">View Doctors</a>
        <a href="Logout" class="logout">Logout</a>
    </div>
</body>
</html>