<%@ page language="java"
contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8"%>

<%@ page import="com.Firstapp.model.Restaurant"%>

<%
Restaurant restaurant =
(Restaurant)request.getAttribute("restaurant");
%>

<!DOCTYPE html>

<html>

<head>

<meta charset="UTF-8">

<title>Edit Restaurant</title>

<link rel="stylesheet"
href="css/admin.css">

</head>

<body>

<div class="admin-wrapper">

<div class="sidebar">

<h2>CraveX</h2>

<ul>

<li><a href="adminDashboard">🏠 Dashboard</a></li>

<li><a href="restaurantManagement" class="active">🍽 Restaurants</a></li>

<li><a href="menuManagement">🍔 Menu</a></li>

<li><a href="orderManagement">📦 Orders</a></li>

<li><a href="userManagement">👥 Users</a></li>

<li><a href="logout">🚪 Logout</a></li>

</ul>

</div>

<div class="main-content">

<div class="topbar">

<h1>Edit Restaurant</h1>

</div>

<div class="form-card">

<form action="updateRestaurant" method="post">

<input
type="hidden"
name="restaurantId"
value="<%=restaurant.getRestaurantId()%>">

<div class="form-group">

<label>Restaurant Name</label>

<input
type="text"
name="name"
value="<%=restaurant.getName()%>"
required>

</div>

<div class="form-group">

<label>Cuisine Type</label>

<input
type="text"
name="cuisineType"
value="<%=restaurant.getCuisineType()%>"
required>

</div>

<div class="form-group">

<label>Delivery Time</label>

<input
type="number"
name="deliveryTime"
value="<%=restaurant.getDeliveryTime()%>"
required>

</div>

<div class="form-group">

<label>Address</label>

<textarea
name="address"
rows="3"
required><%=restaurant.getAddress()%></textarea>

</div>

<div class="form-group">

<label>Rating</label>

<input
type="number"
step="0.1"
name="rating"
value="<%=restaurant.getRating()%>"
required>

</div>

<div class="form-group">

<label>Image URL</label>

<input
type="text"
name="imageURL"
value="<%=restaurant.getImageURL()%>"
required>

</div>

<button
type="submit"
class="add-btn">

Update Restaurant

</button>

</form>

</div>

</div>

</div>

</body>

</html>