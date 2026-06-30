<%@ page language="java"
contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8"%>

<!DOCTYPE html>

<html>

<head>

<meta charset="UTF-8">

<title>Add Restaurant</title>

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

<li><a href="restaurantManagement" class="active">🍽 Restaurants</a></li>

<li><a href="menuManagement">🍔 Menu</a></li>

<li><a href="orderManagement">📦 Orders</a></li>

<li><a href="userManagement">👥 Users</a></li>

<li><a href="logout">🚪 Logout</a></li>

</ul>

</div>

<!-- Main -->

<div class="main-content">

<div class="topbar">

<h1>Add Restaurant</h1>

</div>

<div class="form-card">

<form action="addRestaurant" method="post">

<div class="form-group">

<label>Restaurant Name</label>

<input
type="text"
name="name"
required>

</div>

<div class="form-group">

<label>Cuisine Type</label>

<input
type="text"
name="cuisineType"
required>

</div>

<div class="form-group">

<label>Delivery Time (Minutes)</label>

<input
type="number"
name="deliveryTime"
required>

</div>

<div class="form-group">

<label>Address</label>

<textarea
name="address"
rows="3"
required></textarea>

</div>

<div class="form-group">

<label>Admin User ID</label>

<input
type="number"
name="adminUserId"
required>

</div>

<div class="form-group">

<label>Rating</label>

<input
type="number"
step="0.1"
min="1"
max="5"
name="rating"
required>

</div>

<div class="form-group">

<label>Image URL</label>

<input
type="text"
name="imageURL"
required>

</div>

<div class="form-group">

<label>Status</label>

<select name="isActive">

<option value="true">Active</option>

<option value="false">Inactive</option>

</select>

</div>

<button
type="submit"
class="add-btn">

Add Restaurant

</button>

</form>

</div>

</div>

</div>

</body>

</html>