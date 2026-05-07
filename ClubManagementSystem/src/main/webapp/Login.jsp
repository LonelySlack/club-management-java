<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%
    String error = (String) request.getAttribute("error");
    String message = (String) request.getAttribute("message");
    if (message == null) {
        message = request.getParameter("message");
    }
%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Login</title>
<link rel="stylesheet" href="form.css">
<link rel="icon" type="image/x-icon" href="https://cdn-b.heylink.me/media/users/og_image/a1adb54527104a50ac887d6a299ee511.webp">
</head>
<body>
<% if (error != null) { %>
    <div style="max-width:400px;margin:0 auto 16px;padding:12px;background:#f8d7da;color:#721c24;border:1px solid #f5c6cb;border-radius:8px;text-align:center;"><%= error %></div>
<% } else if (message != null) { %>
    <div style="max-width:400px;margin:0 auto 16px;padding:12px;background:#d4edda;color:#155724;border:1px solid #c3e6cb;border-radius:8px;text-align:center;"><%= message %></div>
<% } %>
<div class="wrapper">
        <div class="logo">
            <img src="https://cdn-b.heylink.me/media/users/og_image/a1adb54527104a50ac887d6a299ee511.webp" alt="uitm">
        </div>
        <div class="text-center mt-4 name">
            <h1 style=text-align:center>LOG IN</h1>
        </div>
        <form class="p-3 mt-3" action="LoginServlet" method="post">
            <div class="form-field d-flex align-items-center">
                <span class="far fa-user"></span>
                <input type="text" name="student_id" id="student_id" placeholder="Student ID" required>
            </div>
            <div class="form-field d-flex align-items-center">
                <span class="fas fa-key"></span>
                <input type="password" name="password" id="pwd" placeholder="Password" required>
            </div>
            <button class="btn mt-3">LOG IN</button>
        </form>
        <div class="text-center fs-6">
            <p style=text-align:center><a href="ResetPassword.jsp">Forget password?</a> or <a href="Signup.jsp">Sign up</a></p>
        </div>
    </div>
</body>
</html>