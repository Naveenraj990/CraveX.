<%@ page language="java"
contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8"%>

<%@ page import="java.util.List"%>
<%@ page import="com.Firstapp.model.Restaurant"%>
<%@ page import="com.Firstapp.model.User"%>

<%
User user=(User)session.getAttribute("user");

if(user==null){
    response.sendRedirect("login.jsp");
    return;
}

List<Restaurant> restaurants=
(List<Restaurant>)request.getAttribute("restaurants");
%>

<!DOCTYPE html>

<html>

<head>

<meta charset="UTF-8">

<title>Restaurant Management</title>

<link rel="stylesheet"
href="css/admin.css">

</head>

<body>

<div class="admin-wrapper">

<div class="sidebar">

<h2>CraveX</h2>

<ul>

<li><a href="adminDashboard">🏠 Dashboard</a></li>

<li><a href="restaurantManagement"
class="active">🍽 Restaurants</a></li>

<li><a href="menuManagement">🍔 Menu</a></li>

<li><a href="orderManagement">📦 Orders</a></li>

<li><a href="userManagement">👥 Users</a></li>

<li><a href="logout">🚪 Logout</a></li>

</ul>

</div>

<div class="main-content">

<div class="topbar">



<div class="admin-user">

<%=user.getUsername()%>

</div>

</div>

<div class="topbar">

<h1>Restaurant Management</h1>

<a href="addRestaurant.jsp"
class="add-btn">

+ Add Restaurant

</a>

</div>

<div class="section-card">

<table class="admin-table">

<tr>

<th>ID</th>

<th>Image</th>

<th>Name</th>

<th>Cuisine</th>

<th>Rating</th>

<th>Delivery</th>

<th>Status</th>

<th>Action</th>

</tr>

<%

for(Restaurant r:restaurants){

%>

<tr>

<td><%=r.getRestaurantId()%></td>

<td>

<img
src="<%=r.getImageURL()%>"
width="70"
height="70"
style="border-radius:10px;">

</td>

<td><%=r.getName()%></td>

<td><%=r.getCuisineType()%></td>

<td>⭐ <%=r.getRating()%></td>

<td><%=r.getDeliveryTime()%> mins</td>

<td>

<span class="status <%=r.isActive()?"delivered":"cancelled"%>">

<%=r.isActive()?"Active":"Inactive"%>

</span>

</td>

<td>

<a class="edit-btn"
href="editRestaurant?id=<%=r.getRestaurantId()%>">

✏ Edit

</a>

&nbsp;&nbsp;

<a class="delete-btn"
href="deleteRestaurant?id=<%=r.getRestaurantId()%>"
onclick="return confirm('Delete Restaurant?')">

🗑 Delete

</a>

</td>

</tr>

<%

}

%>

</table>

</div>

</div>

</div>

</body>

</html>