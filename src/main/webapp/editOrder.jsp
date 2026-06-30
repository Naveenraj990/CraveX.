<%@ page language="java"
contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8"%>

<%@ page import="com.Firstapp.model.OrderTable"%>

<%
OrderTable order =
(OrderTable)request.getAttribute("order");
%>

<!DOCTYPE html>

<html>

<head>

<meta charset="UTF-8">

<title>Edit Order</title>

<link rel="stylesheet"
href="css/admin.css">

</head>

<body>

<div class="admin-wrapper">

<div class="sidebar">

<h2>FoodHub</h2>

<ul>

<li><a href="adminDashboard">🏠 Dashboard</a></li>

<li><a href="restaurantManagement">🍽 Restaurants</a></li>

<li><a href="menuManagement">🍔 Menu</a></li>

<li><a href="orderManagement" class="active">📦 Orders</a></li>

<li><a href="userManagement">👥 Users</a></li>

<li><a href="logout">🚪 Logout</a></li>

</ul>

</div>

<div class="main-content">

<div class="topbar">

<h1>Update Order Status</h1>

</div>

<div class="form-card">

<form action="updateOrder" method="post">

<input
type="hidden"
name="orderId"
value="<%=order.getOrderId()%>">

<div class="form-group">

<label>Status</label>

<select name="status">

<option value="pending"
<%=order.getStatus().equals("pending")?"selected":""%>>
Pending
</option>

<option value="preparing"
<%=order.getStatus().equals("preparing")?"selected":""%>>
Preparing
</option>

<option value="out for delivery"
<%=order.getStatus().equals("out for delivery")?"selected":""%>>
Out For Delivery
</option>

<option value="delivered"
<%=order.getStatus().equals("delivered")?"selected":""%>>
Delivered
</option>

<option value="cancelled"
<%=order.getStatus().equals("cancelled")?"selected":""%>>
Cancelled
</option>

</select>

</div>

<button
type="submit"
class="add-btn">

Update Order

</button>

</form>

</div>

</div>

</div>

</body>

</html>