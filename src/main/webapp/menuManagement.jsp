<%@ page language="java"
contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8"%>

<%@ page import="java.util.List"%>
<%@ page import="com.Firstapp.model.Menu"%>
<%@ page import="com.Firstapp.model.User"%>

<%
User user=(User)session.getAttribute("user");

if(user==null){
    response.sendRedirect("login.jsp");
    return;
}

List<Menu> menus=
(List<Menu>)request.getAttribute("menus");
%>

<!DOCTYPE html>

<html>

<head>

<meta charset="UTF-8">

<title>Menu Management</title>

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

<li><a href="menuManagement" class="active">🍔 Menu</a></li>

<li><a href="orderManagement">📦 Orders</a></li>

<li><a href="userManagement">👥 Users</a></li>

<li><a href="logout">🚪 Logout</a></li>

</ul>

</div>

<!-- Main -->

<div class="main-content">

<div class="topbar">

<h1>Menu Management</h1>

<div class="admin-user">

Welcome,
<%=user.getUsername()%>

</div>

</div>

<div class="topbar">



<a href="addMenu.jsp"
class="add-btn">

+ Add Menu Item

</a>

</div>

<br><br>

<div class="section-card">

<table class="admin-table">

<tr>

<th>ID</th>

<th>Image</th>

<th>Item</th>

<th>Description</th>

<th>Restaurant ID</th>

<th>Price</th>

<th>Category</th>

<th>Status</th>

<th>Action</th>

</tr>

<%

if(menus!=null){

for(Menu m:menus){

%>

<tr>

<td>

<%=m.getMenuId()%>

</td>

<td>

<img
src="<%=m.getImageURL()%>"
width="70"
height="70"
style="border-radius:10px;">

</td>

<td>

<%=m.getItemName()%>

</td>

<td>

<%=m.getDescription()%>

</td>

<td>

<%=m.getRestaurantId()%>

</td>

<td>

₹<%=m.getPrice()%>

</td>

<td>

<%=m.getCategory()%>

</td>

<td>

<span class="status <%=m.isAvailable()?"delivered":"cancelled"%>">

<%=m.isAvailable()?"Available":"Out Of Stock"%>

</span>

</td>

<td>

<a class="edit-btn"
href="editMenu?id=<%=m.getMenuId()%>">

✏ Edit

</a>

&nbsp;&nbsp;

<a class="delete-btn"
href="deleteMenu?id=<%=m.getMenuId()%>"
onclick="return confirm('Delete Menu Item?')">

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