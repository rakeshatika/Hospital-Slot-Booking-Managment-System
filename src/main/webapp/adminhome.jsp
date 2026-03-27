<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Admin Home</title>

<style>
    body {
        font-family: Arial, sans-serif;
        background: linear-gradient(to right, #11998e, #38ef7d);
        margin: 0;
        min-height: 100vh;
        display: flex;
        justify-content: center;
        align-items: center;
    }

    .success-container {
        background: #ffffff;
        padding: 40px 50px;
        border-radius: 12px;
        box-shadow: 0 6px 15px rgba(0,0,0,0.25);
        text-align: center;
        width: 450px;
    }

    h2 {
        color: #28a745;
        margin-bottom: 15px;
        font-size: 24px;
    }

    p {
        color: #555;
        font-size: 16px;
        margin-bottom: 25px;
    }

    a {
        display: inline-block;
        padding: 12px 28px;
        background: #007bff;
        color: #ffffff;
        text-decoration: none;
        border-radius: 6px;
        font-weight: bold;
        transition: background 0.3s, transform 0.2s;
    }

    a:hover {
        background: #0056b3;
        transform: scale(1.05);
    }
</style>
</head>

<body>

<div class="success-container">
    <h2>Successfully Added the Doctor 🎉</h2>
    <p>The doctor has been added to the system.</p>

    <a href="AdminDashboard.jsp">Back to Dashboard</a>
</div>

</body>
</html>