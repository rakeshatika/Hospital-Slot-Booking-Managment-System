<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Add Doctor</title>

<style>
    body {
        font-family: Arial, sans-serif;
        background: linear-gradient(to right, #cfd9df, #e2ebf0);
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
        margin-bottom: 20px;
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
        border-color: #007bff;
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

    .back {
        display: block;
        text-align: center;
        margin-top: 15px;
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
    <h2>Add Doctor</h2>

    <form action="addDoctorservlet" method="post">

        <label>Doctor Username</label>
        <input type="text" name="username" placeholder="Doctor Username" required>

        <label>Password</label>
        <input type="password" name="password" placeholder="Password" required>

        <label>Specialization</label>
        <input type="text" name="specialization" placeholder="Specialization" required>

        <label>Available From</label>
        <input type="time" name="availableFrom" required>

        <label>Available To</label>
        <input type="time" name="availableTo" required>

        <button type="submit">Add Doctor</button>
    </form>

    <a href="admin-dashboard.jsp" class="back">← Back to Dashboard</a>
</div>

</body>
</html>

</body>
</html>