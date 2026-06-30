<%@ page language="java"
contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8"%>

<%@ page import="java.util.List"%>
<%@ page import="com.Firstapp.model.User"%>

<%
List<User> users =
(List<User>)request.getAttribute("users");
%>

<!DOCTYPE html>

<html>

<head>

<meta charset="UTF-8">

<title>User Management</title>

<link rel="stylesheet"
href="css/admin.css">

</head>

<body>

<div class="admin-wrapper">

<!-- Sidebar -->

<div class="sidebar">

<h2>CraveX</h2>

<ul>

<li><a href="adminDashboard">🏠 Dashboard</a></li>

<li><a href="restaurantManagement">🍽 Restaurants</a></li>

<li><a href="menuManagement">🍔 Menu</a></li>

<li><a href="orderManagement">📦 Orders</a></li>

<li><a href="userManagement"
class="active">👥 Users</a></li>

<li><a href="logout">🚪 Logout</a></li>

</ul>

</div>

<!-- Main -->

<div class="main-content">

<div class="topbar">

<h1>User Management</h1>

</div>

<div class="section-card">

<table class="admin-table">

<tr>

<th>ID</th>

<th>Username</th>

<th>Email</th>

<th>Address</th>

<th>Role</th>

<th>Action</th>

</tr>

<%

if(users!=null){

for(User u:users){

%>

<tr>

<td><%=u.getUserid()%></td>

<td><%=u.getUsername()%></td>

<td><%=u.getEmail()%></td>

<td><%=u.getAddress()%></td>

<td>

<span class="status <%=u.getRole().equals("admin")?"delivered":"pending"%>">

<%=u.getRole()%>

</span>

</td>

<td>

<a class="edit-btn"
href="editUser?id=<%=u.getUserid()%>">

✏ Edit

</a>

&nbsp;&nbsp;

<a class="delete-btn"
href="deleteUser?id=<%=u.getUserid()%>"
onclick="return confirm('Delete User?')">

🗑 Delete

</a>

</td>

</tr>

<%

}

}

%>

</table>

</div>

</div>

</div>

</body>

</html>