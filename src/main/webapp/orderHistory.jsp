<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ page import="java.util.List"%>
<%@ page import="com.Firstapp.model.OrderTable"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<link rel="stylesheet"
href="css/style.css">
</head>
<body>
<%
List<OrderTable> orders =
(List<OrderTable>)
request.getAttribute("orders");
%>

<div class="navbar">

   <h1 class="logo">

Crave<span>X</span>

</h1>

</div>

<div class="history-container">

    <div class="history-header">

        <h1>📦 Order History</h1>

        <p>
            View all your previous orders
        </p>

    </div>

<%
if(orders != null && !orders.isEmpty()){

for(OrderTable order : orders){
%>

<div class="order-card">

    <div class="order-left">

        <div class="order-icon">
            🍽️
        </div>

        <div class="order-info">

            <h2>
                Order #FDH<%=order.getOrderId()%>
            </h2>

            <p class="restaurant-name">
               <%=order.getRestaurantName()%>
            </p>

            <p class="amount">
                ₹<%=order.getTotalAmount()%>
            </p>
            
            <p class="payment">
    Payment :
   <%
String payment = order.getPaymentMethod();

if(payment == null){
    payment = "pending";
}
%>

<span class="<%=payment.toLowerCase()%>">
    <%=payment%>
</span>
</p>

        </div>

    </div>

    <div class="order-right">

        <span class="status <%=order.getStatus()%>">
            <%=order.getStatus()%>
        </span>

        <p class="order-date">
            <%=order.getOrderDate()%>
        </p>

        <a href="#"
           class="reorder-btn">

            Reorder

        </a>

    </div>

</div>

<%
}
}
else{
%>

<div class="empty-history">

    <h2>

        No Orders Found 😔

    </h2>

    <p>

        Start ordering delicious food

    </p>

</div>

<%
}
%>

<div class="history-btn">

<a href="restaurants"
class="home-btn">

🏠 Back To Home

</a>

</div>

</div>




</body>
</html>