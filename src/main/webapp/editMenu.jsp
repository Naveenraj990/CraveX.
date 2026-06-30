<%@ page language="java"
contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8"%>

<%@ page import="com.Firstapp.model.Menu"%>

<%
Menu menu = (Menu)request.getAttribute("menu");
%>

<!DOCTYPE html>

<html>

<head>

<meta charset="UTF-8">

<title>Edit Menu</title>

<link rel="stylesheet"
href="css/admin.css">

</head>

<body>

<div class="admin-wrapper">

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

<div class="main-content">

<div class="topbar">

<h1>Edit Menu Item</h1>

</div>

<div class="form-card">

<form action="updateMenu" method="post">

<input
type="hidden"
name="menuId"
value="<%=menu.getMenuId()%>">

<div class="form-group">

<label>Restaurant ID</label>

<input
type="number"
name="restaurantId"
value="<%=menu.getRestaurantId()%>"
required>

</div>

<div class="form-group">

<label>Item Name</label>

<input
type="text"
name="itemName"
value="<%=menu.getItemName()%>"
required>

</div>

<div class="form-group">

<label>Description</label>

<textarea
name="description"
rows="4"
required><%=menu.getDescription()%></textarea>

</div>

<div class="form-group">

<label>Price</label>

<input
type="number"
step="0.01"
name="price"
value="<%=menu.getPrice()%>"
required>

</div>

<div class="form-group">

<label>Category</label>

<input
type="text"
name="category"
value="<%=menu.getCategory()%>"
required>

</div>

<div class="form-group">

<label>Image URL</label>

<input
type="text"
name="imageURL"
value="<%=menu.getImageURL()%>"
required>

</div>

<div class="form-group">

<label>Availability</label>

<select name="available">

<option value="true"
<%=menu.isAvailable()?"selected":""%>>

Available

</option>

<option value="false"
<%=!menu.isAvailable()?"selected":""%>>

Out Of Stock

</option>

</select>

</div>

<button
type="submit"
class="add-btn">

Update Menu

</button>

</form>

</div>

</div>

</div>

</body>

</html>