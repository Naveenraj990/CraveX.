<%@ page language="java" contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8"%>
<%@page import="java.util.HashMap"%>
<%@page import="java.util.LinkedHashMap"%>

<!DOCTYPE html>
<html>

<head>

<meta charset="UTF-8">

<title>Reports</title>

<link rel="stylesheet" href="css/admin.css">

</head>

<body>

<div class="admin-wrapper">

<div class="sidebar">

<h2>CraveX</h2>

<ul>

<li><a href="adminDashboard">🏠 Dashboard</a></li>

<li><a href="restaurantManagement">🍽 Restaurants</a></li>

<li><a href="menuManagement">🍔 Menu</a></li>

<li><a href="orderManagement">📦 Orders</a></li>

<li><a href="userManagement">👥 Users</a></li>

<li><a href="reportManagement" class="active">📈 Reports</a></li>

<li><a href="logout">🚪 Logout</a></li>

</ul>

</div>

<div class="main-content">

<div class="topbar">

<h1>Reports</h1>

</div>



<div class="report-cards">

<div class="report-card card1">
    <div class="icon-circle">🍽</div>

    <div class="report-content">
        <h5>Total Restaurants</h5>
        <h2><%=request.getAttribute("totalRestaurants")%></h2>
        <p>Registered Restaurants</p>
    </div>
</div>

<div class="report-card card2">
    <div class="icon-circle">👥</div>

    <div class="report-content">
        <h5>Total Users</h5>
        <h2><%=request.getAttribute("totalUsers")%></h2>
        <p>Active Customers</p>
    </div>
</div>

<div class="report-card card3">
    <div class="icon-circle">📦</div>

    <div class="report-content">
        <h5>Total Orders</h5>
        <h2><%=request.getAttribute("totalOrders")%></h2>
        <p>Orders Received</p>
    </div>
</div>

<div class="report-card card4">
    <div class="icon-circle">💰</div>

    <div class="report-content">
        <h5>Total Revenue</h5>
        <h2>₹<%=String.format("%,.0f",(Double)request.getAttribute("totalRevenue"))%></h2>
        <p>Total Earnings</p>
    </div>
</div>

</div>
<div class="report-grid">

    <!-- Top Selling Menu -->
    <div class="report-box">

        <h2>🔥 Top Selling Menu</h2>

        <table class="admin-table">

            <tr>
                <th>Item</th>
                <th>Orders Sold</th>
            </tr>

            <%
            LinkedHashMap<String,Integer> topItems =
            (LinkedHashMap<String,Integer>)request.getAttribute("topItems");

            for(String item : topItems.keySet()){
            %>

            <tr>

                <td><%=item%></td>

                <td>
                    <span class="count-badge orange">
                        <%=topItems.get(item)%>
                    </span>
                </td>

            </tr>

            <%
            }
            %>

        </table>

    </div>

    <!-- Revenue -->
    <div class="report-box">

        <h2>💳 Revenue By Payment</h2>

        <table class="admin-table">

            <tr>
                <th>Payment</th>
                <th>Revenue</th>
            </tr>

            <%
            HashMap<String,Double> payment =
            (HashMap<String,Double>)request.getAttribute("paymentReport");

            for(String key : payment.keySet()){
            %>

            <tr>

                <td>
                    <span class="payment-tag <%=key.toLowerCase()%>">
                        <%=key.toUpperCase()%>
                    </span>
                </td>

                <td>
                    <span class="money-badge">
                        ₹<%=String.format("%,.0f",payment.get(key))%>
                    </span>
                </td>

            </tr>

            <%
            }
            %>

        </table>

    </div>

    <!-- Order Status -->
    <div class="report-box">

        <h2>📦 Order Status Report</h2>

        <table class="admin-table">

            <tr>
                <th>Status</th>
                <th>Orders</th>
            </tr>

            <%
            HashMap<String,Integer> status =
            (HashMap<String,Integer>)request.getAttribute("statusReport");

            for(String key : status.keySet()){
            %>

            <tr>

                <td>

                    <span class="status-badge <%=key.toLowerCase().replace(" ","-")%>">

                        <%=key%>

                    </span>

                </td>

                <td>

                    <span class="count-badge blue">

                        <%=status.get(key)%>

                    </span>

                </td>

            </tr>

            <%
            }
            %>

        </table>

    </div>

</div>

</div>

</div>

</div>

</body>

</html>