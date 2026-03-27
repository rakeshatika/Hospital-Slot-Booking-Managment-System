<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Doctor Added Successfully</title>

<style>
    body {
        font-family: Arial, sans-serif;
        background: linear-gradient(to right, #56ab2f, #a8e063);
        margin: 0;
        min-height: 100vh;
        display: flex;
        justify-content: center;
        align-items: center;
    }

    .success-box {
        background: #ffffff;
        padding: 40px 50px;
        border-radius: 12px;
        box-shadow: 0 6px 15px rgba(0,0,0,0.25);
        text-align: center;
        width: 420px;
    }

    h1 {
        color: #28a745;
        margin-bottom: 15px;
    }

    p {
        font-size: 16px;
        color: #555;
        margin-bottom: 25px;
    }

    a {
        display: inline-block;
        padding: 12px 25px;
        background: #007bff;
        color: white;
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

<div class="success-box">
    <h1>Doctor Added Successfully 🎉</h1>
    <p>The doctor has been added to the system.</p>

    <a href="admin-dashboard.jsp">Go to Dashboard</a>
</div>

</body>
</html>