<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%
    String sessionStudentId = (String) session.getAttribute("studentId");
    String studentId = (String) request.getAttribute("student_id");
    if (studentId == null) {
        studentId = sessionStudentId;
    }
    String name = (String) request.getAttribute("name");
    String ic = (String) request.getAttribute("ic");
    String email = (String) request.getAttribute("email");
    String contNum = (String) request.getAttribute("cont_num");
    String faculty = (String) request.getAttribute("faculty");
    String program = (String) request.getAttribute("program");
    String year = (String) request.getAttribute("year");
    String error = (String) request.getAttribute("error");
%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Update Profile</title>
<link rel="stylesheet" href="form.css">
<link rel="icon" type="image/x-icon" href="https://cdn-b.heylink.me/media/users/og_image/a1adb54527104a50ac887d6a299ee511.webp">
</head>
<body>
<div class="wrapper">
    <div class="logo">
        <img src="https://cdn-b.heylink.me/media/users/og_image/a1adb54527104a50ac887d6a299ee511.webp" alt="uitm">
    </div>
    <div class="text-center mt-4 name">
        <h1 style="text-align:center">UPDATE PROFILE</h1>
    </div>
    <% if (error != null) { %>
        <p style="color:red; text-align:center;"><%= error %></p>
    <% } %>
    <form class="p-3 mt-3" action="UpdateServlet" method="post">
        <label style="font-size: 0.8rem; color: #888; margin-left: 15px;">Student ID (Cannot be changed)</label>
        <div class="form-field d-flex align-items-center" style="background-color: #f0f0f0; opacity: 0.8;">
            <span class="far fa-user"></span>
            <input type="text" name="student_id_display" value="<%= studentId %>" readonly style="cursor: not-allowed; color: #999;">
        </div>
        
        <label style="font-size: 0.8rem; color: #888; margin-left: 15px;">Full Name</label>
        <div class="form-field d-flex align-items-center">
            <span class="far fa-user"></span>
            <input type="text" name="name" placeholder="Full Name" value="<%= name != null ? name : "" %>" required>
        </div>
        <div class="form-field d-flex align-items-center">
            <span class="far fa-user"></span>
            <input type="text" name="ic" placeholder="IC Number" value="<%= ic != null ? ic : "" %>" required>
        </div>
        <div class="form-field d-flex align-items-center">
            <span class="far fa-user"></span>
            <input type="text" name="email" placeholder="Email" value="<%= email != null ? email : "" %>" required>
        </div>
        <div class="form-field d-flex align-items-center">
            <span class="far fa-user"></span>
            <input type="text" name="cont_num" placeholder="Contact Number" value="<%= contNum != null ? contNum : "" %>" required>
        </div>
        <div class="form-field d-flex align-items-center">
            <span class="far fa-user"></span>
            <input type="text" name="faculty" placeholder="Faculty" value="<%= faculty != null ? faculty : "" %>" required>
        </div>
        <div class="form-field d-flex align-items-center">
            <span class="far fa-user"></span>
            <input type="text" name="program" placeholder="Program" value="<%= program != null ? program : "" %>" required>
        </div>
        <div class="form-field d-flex align-items-center">
            <span class="far fa-user"></span>
            <input type="text" name="year" placeholder="Year" value="<%= year != null ? year : "" %>" required>
        </div>
        <button class="btn mt-3">UPDATE</button>
    </form>
    <div class="text-center fs-6">
        <p style="text-align:center"><a href="DisplayServlet">Cancel</a></p>
    </div>
</div>
</body>
</html>
