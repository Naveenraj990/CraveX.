<%@ page language="java"
contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8"%>

<%@ page import="com.Firstapp.model.User"%>
<%@ page import="java.util.List"%>
<%@ page import="com.Firstapp.model.OrderTable"%>

<%
List<OrderTable> recentOrders =
(List<OrderTable>)request.getAttribute("recentOrders");
%>

<%
User user=(User)session.getAttribute("user");

if(user==null){
    response.sendRedirect("login.jsp");
    return;
}
%>

<!DOCTYPE html>

<html>

<head>

<meta charset="UTF-8">

<title>FoodHub Admin</title>

<link rel="stylesheet"
href="css/admin.css">

<link href="https://fonts.googleapis.com/css2?family=Poppins:wght@300;400;500;600;700&display=swap"
rel="stylesheet">

</head>

<body>

<div class="admin-wrapper">

<!-- SIDEBAR -->

<div class="sidebar">

  <h1 class="logo">

Crave<span>X</span></h1>

<ul>

<li>

<a href="adminDashboard"
class="active">

🏠 Dashboard

</a>

</li>

<li>

<a href="restaurantManagement">

🍽 Restaurants

</a>

</li>

<li>

<a href="menuManagement">

🍔 Menu

</a>

</li>

<li>

<a href="orderManagement">

📦 Orders

</a>

</li>

<li>

<a href="userManagement">

👥 Users

</a>

</li>

<li>

<a href="reportManagement">

📈 Reports

</a>

</li>

<li>

<a href="logout">

🚪 Logout

</a>

</li>

</ul>

</div>

<!-- MAIN -->

<div class="main-content">

    <!-- TOP BAR -->
    <div class="topbar">

        <h1>Dashboard</h1>

        <div class="admin-user">
            👤 Welcome, <%=user.getUsername()%>
        </div>

    </div>

    <!-- DASHBOARD CARDS -->
    <div class="dashboard-cards">

        <div class="dashboard-card">
            <h3>🍽 Restaurants</h3>
            <h2><%=request.getAttribute("totalRestaurants")%></h2>
        </div>

        <div class="dashboard-card">
            <h3>👥 Users</h3>
            <h2><%=request.getAttribute("totalUsers")%></h2>
        </div>

        <div class="dashboard-card">
            <h3>📦 Orders</h3>
            <h2><%=request.getAttribute("totalOrders")%></h2>
        </div>

        <div class="dashboard-card">
            <h3>💰 Revenue</h3>
            <h2>
                ₹<%=String.format("%,.2f",
                (Double)request.getAttribute("totalRevenue"))%>
            </h2>
        </div>

    </div>

    <!-- QUICK ACTIONS -->
    <div class="quick-actions">

        <a href="restaurantManagement" class="action-card">
            🍽
            <span>Restaurants</span>
        </a>

        <a href="menuManagement" class="action-card">
            🍔
            <span>Menu</span>
        </a>

        <a href="orderManagement" class="action-card">
            📦
            <span>Orders</span>
        </a>

        <a href="userManagement" class="action-card">
            👥
            <span>Users</span>
        </a>

    </div>

    <!-- RECENT ORDERS -->
    <div class="section-card">

        <h2 style="margin-bottom:20px;">Recent Orders</h2>

        <table class="admin-table">

            <thead>

            <tr>

                <th>Order ID</th>
                <th>User</th>
                <th>Restaurant</th>
                <th>Amount</th>
                <th>Status</th>
                <th>Date</th>

            </tr>

            </thead>

            <tbody>

            <%
            for(OrderTable order : recentOrders){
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

                <td><%=order.getOrderDate()%></td>

            </tr>

            <%
            }
            %>

            </tbody>

        </table>

    </div>

</div>

</div>

</body>

</html>