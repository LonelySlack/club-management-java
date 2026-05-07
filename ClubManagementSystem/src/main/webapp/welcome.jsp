<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%
    String studentId = (String) session.getAttribute("studentId");
    String studentName = (String) session.getAttribute("studentName");
    if (studentId == null) {
        response.sendRedirect("Login.jsp");
        return;
    }
    if (studentName == null) {
        studentName = "Student";
    }
%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Welcome</title>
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
        <h1>Welcome, <%= studentName %></h1>
        <p>Your student ID is <strong><%= studentId %></strong>.</p>
    </div>
    <div style="margin-top:24px; display: flex; justify-content: center; align-items: stretch; gap: 15px;">
        <a href="DisplayServlet" class="btn" style="text-decoration:none; display: flex; align-items: center; justify-content: center; padding: 0 24px; background:#03A9F4; color:#fff; border-radius:25px; width: 160px; height: 45px; font-size: 0.9rem; font-weight: 500;">View Profile</a>
        <a href="delete.jsp" class="btn" style="text-decoration:none; display: flex; align-items: center; justify-content: center; padding: 0 24px; background:#f44336; color:#fff; border-radius:25px; width: 160px; height: 45px; font-size: 0.9rem; font-weight: 500;">Delete Account</a>
    </div>
</div>
</body>
</html>
