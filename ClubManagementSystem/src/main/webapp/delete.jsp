<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%
    String studentId = (String) session.getAttribute("studentId");
    if (studentId == null) {
        response.sendRedirect("Login.jsp");
        return;
    }
    String error = (String) request.getAttribute("error");
%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Delete Account</title>
<link rel="stylesheet" href="form.css">
<link rel="icon" type="image/x-icon" href="https://cdn-b.heylink.me/media/users/og_image/a1adb54527104a50ac887d6a299ee511.webp">
</head>
<body>
<script id="replace_with_navbar" src="nav.js"></script>
<div class="wrapper" style="max-width:480px; margin: 100px auto 0; padding: 32px; text-align:center;">
    <div class="logo">
        <img src="https://cdn-b.heylink.me/media/users/og_image/a1adb54527104a50ac887d6a299ee511.webp" alt="uitm">
    </div>
    <div class="text-center mt-4 name">
        <h1 style="text-align:center">Delete Account</h1>
        <p>Student ID: <strong><%= studentId %></strong></p>
    </div>
    <% if (error != null) { %>
        <div style="margin-bottom:16px;padding:12px;background:#f8d7da;color:#721c24;border:1px solid #f5c6cb;border-radius:8px;"><%= error %></div>
    <% } %>
    <p>Are you sure you want to delete your account? This action cannot be undone.</p>
    <form action="DeleteServlet" method="post">
        <button class="btn mt-3" type="submit" style="background:#f44336;">DELETE MY ACCOUNT</button>
    </form>
    <div style="margin-top:16px;">
        <a href="welcome.jsp" style="color:#03A9F4;">Cancel and return to home</a>
    </div>
</div>
</body>
</html>
