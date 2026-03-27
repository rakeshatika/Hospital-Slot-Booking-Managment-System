<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Register Page</title>

<style>
    body {
        font-family: Arial, sans-serif;
        background: linear-gradient(to right, #43cea2, #185a9d);
        margin: 0;
        height: 100vh;
        display: flex;
        justify-content: center;
        align-items: center;
    }

    .register-container {
        background: #ffffff;
        padding: 30px 40px;
        border-radius: 10px;
        width: 340px;
        box-shadow: 0 4px 12px rgba(0,0,0,0.25);
        text-align: center;
    }

    h2 {
        margin-bottom: 20px;
        color: #333;
    }

    input {
        width: 100%;
        padding: 10px;
        margin: 10px 0;
        border: 1px solid #ccc;
        border-radius: 5px;
        font-size: 14px;
    }

    input:focus {
        outline: none;
        border-color: #43cea2;
    }

    button {
        width: 100%;
        padding: 10px;
        margin-top: 15px;
        background-color: #43cea2;
        color: white;
        border: none;
        border-radius: 5px;
        font-size: 16px;
        font-weight: bold;
        cursor: pointer;
        transition: background-color 0.3s;
    }

    button:hover {
        background-color: #36b08b;
    }

    p {
        margin-top: 15px;
        font-size: 14px;
    }

    a {
        color: #185a9d;
        text-decoration: none;
        font-weight: bold;
    }

    a:hover {
        text-decoration: underline;
    }
</style>
</head>

<body>
    <div class="register-container">
        <h2>Register Here</h2>

        <form action="RegisterServlet" method="post">
            <input type="text" name="username" placeholder="Username" required>
            <input type="email" name="email" placeholder="Email" required>
            <input type="password" name="password" placeholder="Password" required>

            <button type="submit">Register</button>

            <p>Already Registered? <a href="Login.jsp">Login</a></p>
        </form>
    </div>
</body>
</html>