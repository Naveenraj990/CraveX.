<%@ page language="java"
contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8"%>

<!DOCTYPE html>

<html>

<head>

<meta charset="UTF-8">

<title>Add Menu</title>

<link rel="stylesheet"
href="css/admin.css">

</head>

<body>

<div class="admin-wrapper">

<div class="sidebar">

<h1 class="logo">

Crave<span>X</span>

</h1>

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

<h1>Add Menu Item</h1>

</div>

<div class="form-card">

<form action="addMenu" method="post">

<div class="form-group">

<label>Restaurant ID</label>

<input
type="number"
name="restaurantId"
required>

</div>

<div class="form-group">

<label>Item Name</label>

<input
type="text"
name="itemName"
required>

</div>

<div class="form-group">

<label>Description</label>

<textarea
name="description"
rows="4"
required></textarea>

</div>

<div class="form-group">

<label>Price</label>

<input
type="number"
step="0.01"
name="price"
required>

</div>

<div class="form-group">

<label>Category</label>

<input
type="text"
name="category"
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

<label>Available</label>

<select name="available">

<option value="true">Available</option>

<option value="false">Out Of Stock</option>

</select>

</div>

<button
type="submit"
class="add-btn">

Add Menu Item

</button>

</form>

</div>

</div>

</div>

</body>

</html>