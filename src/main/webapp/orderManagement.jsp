<%@ page language="java"
contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8"%>

<%@ page import="java.util.List"%>
<%@ page import="com.Firstapp.model.OrderTable"%>
<%@ page import="com.Firstapp.model.User"%>

<%
User user=(User)session.getAttribute("user");

if(user==null){
    response.sendRedirect("login.jsp");
    return;
}

List<OrderTable> orders=
(List<OrderTable>)request.getAttribute("orders");
%>

<!DOCTYPE html>

<html>

<head>

<meta charset="UTF-8">

<title>Order Management</title>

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

<li><a href="menuManagement">🍔 Menu</a></li>

<li><a href="orderManagement"
class="active">📦 Orders</a></li>

<li><a href="userManagement">👥 Users</a></li>

<li><a href="logout">🚪 Logout</a></li>

</ul>

</div>

<div class="main-content">

<h1>Order Management</h1>

<div class="section-card">

<table class="admin-table">

<tr>

<th>Order ID</th>

<th>User</th>
<th>Restaurant</th>

<th>Total</th>

<th>Status</th>

<th>Payment</th>

<th>Date</th>

<th>Action</th>

</tr>

<%

if(orders!=null){

for(OrderTable order:orders){

%>

<tr>

<td><%=order.getOrderId()%></td>

<td><%=order.getUsername()%></td>

<td><%=order.getRestaurantName()%></td>

<td>₹<%=order.getTotalAmount()%></td>

<td>

<span class="status <%=order.getStatus().replace(" ","").toLowerCase()%>">

<%=order.getStatus()%>

</span>

</td>

<td><%=order.getPaymentMethod()%></td>

<td><%=order.getOrderDate()%></td>

<td>

<a class="edit-btn"
href="editOrder?id=<%=order.getOrderId()%>">

✏ Update Status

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