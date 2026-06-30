<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="com.Firstapp.model.User"%>

<%
User user =
(User)session.getAttribute("user");

if(user == null){
    response.sendRedirect("login.jsp");
    return;
}
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>My Account</title>

<link rel="stylesheet"
href="css/style.css">

<link rel="preconnect"
href="https://fonts.googleapis.com">

<link href="https://fonts.googleapis.com/css2?family=Poppins:wght@300;400;500;600;700&display=swap"
rel="stylesheet">

</head>

<body>

<div class="navbar">

   <h1 class="logo">

Crave<span>X</span>

</h1>

</div>


<div class="account-wrapper">

    <!-- LEFT CARD -->

    <div class="profile-left">
    
    <h1>Profile</h1>

<p class="profile-subtitle">
Manage your personal information

</p>

       
        <div class="profile-top"></div>

<div class="avatar">

    👤

</div>

<h2>
<%=user.getUsername()%>
</h2>
<div class="user-badge">

    <%=user.getRole()%>

</div>


<hr>

<div class="quote">



<p>

❝Good food is all the sweeter
when shared with good friends.❝

</p>

</div>

<div class="member-date">

Member Since

<br><br>

📅 Jun 2026

</div>

    </div>

    <!-- RIGHT CARD -->

    <!-- RIGHT CARD -->

<div class="profile-right">

    <h1>My Profile</h1>

    <p class="profile-subtitle">
        Manage your personal information
    </p>

    <!-- USERNAME -->

    <div class="info-card">

        <div class="icon-box">
            👤
        </div>

        <div class="info-content">

            <label>Username</label>

            <h3>
                <%=user.getUsername()%>
            </h3>

        </div>

        <a href="editProfile.jsp">
            Edit
        </a>

    </div>

    <!-- EMAIL -->

    <div class="info-card">

        <div class="icon-box">
            📧
        </div>

        <div class="info-content">

            <label>Email</label>

            <h3>
                <%=user.getEmail()%>
            </h3>

        </div>

        <a href="editProfile.jsp">
            Edit
        </a>

    </div>

    <!-- ROLE -->

    <div class="info-card">

        <div class="icon-box">
            🛡️
        </div>

        <div class="info-content">

            <label>Role</label>

            <h3>
                <%=user.getRole()%>
            </h3>

        </div>

    </div>

    <!-- ADDRESS -->

    <div class="info-card">

        <div class="icon-box">
            📍
        </div>

        <div class="info-content">

            <label>Address</label>

            <h3>
                <%=user.getAddress()%>
            </h3>

        </div>

        <a href="editProfile.jsp">
            Edit
        </a>

    </div>

    <!-- ACTIONS INSIDE PROFILE -->

    <div class="account-actions">

        <a href="orderHistory"
           class="action-card purple">

            <span class="action-icon">📦</span>

            <h3>Order History</h3>

            <p>View your orders</p>

        </a>

        <a href="editProfile.jsp"
           class="action-card blue">

            <span class="action-icon">✏️</span>

            <h3>Edit Profile</h3>

            <p>Update account details</p>

        </a>

       <a href="restaurants"
   class="action-card orange">

    🏠

    <h3>Back Home</h3>

    <p>Browse restaurants</p>

</a>

        <a href="logout"
           class="action-card red">

            <span class="action-icon">🚪</span>

            <h3>Logout</h3>

            <p>Sign out safely</p>

        </a>

    </div>


</div>


</div>

</body>
</html>