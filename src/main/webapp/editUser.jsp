<%@ page language="java"
contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8"%>

<%@ page import="com.Firstapp.model.User"%>

<%
User user = (User)request.getAttribute("user");
%>

<!DOCTYPE html>
<html>
<head>

<meta charset="UTF-8">

<title>Edit User</title>

<link rel="stylesheet"
href="css/admin.css">

</head>

<<body>

<div class="admin-wrapper">

<div class="sidebar">

  <h1 class="logo">

Crave<span>X</span></h1>

<ul>

<li><a href="adminDashboard">🏠 Dashboard</a></li>

<li><a href="restaurantManagement">🍽 Restaurants</a></li>

<li><a href="menuManagement">🍔 Menu</a></li>

<li><a href="orderManagement">📦 Orders</a></li>

<li><a href="userManagement" class="active">👥 Users</a></li>

<li><a href="logout">🚪 Logout</a></li>

</ul>

</div>

<div class="main-content">

<div class="topbar">

<h1>Edit User</h1>

</div>

<div class="form-card">

<form action="updateUser" method="post">

<input
type="hidden"
name="userId"
value="<%=user.getUserid()%>">

<div class="form-group">

<label>Username</label>

<input
type="text"
name="username"
value="<%=user.getUsername()%>"
required>

</div>

<div class="form-group">

<label>Email</label>

<input
type="email"
name="email"
value="<%=user.getEmail()%>"
required>

</div>

<div class="form-group">

<label>Address</label>

<textarea
name="address"
rows="3"
required><%=user.getAddress()%></textarea>

</div>

<div class="form-group">

<label>Role</label>

<select name="role">

<option value="user"
<%=user.getRole().equals("user")?"selected":""%>>

User

</option>

<option value="admin"
<%=user.getRole().equals("admin")?"selected":""%>>

Admin

</option>

</select>

</div>

<button
type="submit"
class="add-btn">

Update User

</button>

</form>

</div>

</div>

</div>

</body>
</html>