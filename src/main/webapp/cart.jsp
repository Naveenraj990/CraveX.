<%@ page import="com.Firstapp.cart.Cart"%>
<%@ page import="com.Firstapp.cart.CartItem"%>
<%@ page import="com.Firstapp.model.User" %>

<!DOCTYPE html>

<html>
<head>
<meta charset="UTF-8">
<title>Your Cart</title>

<link rel="stylesheet" href="css/style.css">
<link rel="stylesheet"
href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.2/css/all.min.css">

</head>
<body>

<%
User user =
(User)session.getAttribute("user");

if(user == null){

    response.sendRedirect("login.jsp");
    return;
}
%>

<div class="navbar">
    <h1 class="logo">

Crave<span>X</span></h1>
</div>

<%
Cart cart = (Cart)session.getAttribute("cart");

double total = 0;
%>

<div class="cart-container">

<%
if(cart != null && !cart.getItems().isEmpty()){

for(CartItem item : cart.getItems().values()){

total += item.getTotalPrice();
%>

<div class="cart-item">


<div class="item-layout">

    <img
    src="https://images.unsplash.com/photo-1513104890138-7c749659a591"
    class="cart-food-img">

    <div class="item-details">

        <h3><%= item.getItemName() %></h3>

    <p>
        Price :
        Rs <%= item.getPrice() %>
    </p>

    <p>
        Amount :
        Rs <%= item.getTotalPrice() %>
    </p>

    <form action="updateCart"
          method="post"
          class="qty-controls">

        <input type="hidden"
               name="menuId"
               value="<%= item.getMenuId()%>">

        <button type="submit"
                name="action"
                value="decrease"
                class="qty-btn">
            -
        </button>

        <span class="qty-number">
            <%= item.getQuantity()%>
        </span>

        <button type="submit"
                name="action"
                value="increase"
                class="qty-btn">
            +
        </button>

    </form>
    <form action="removeFromCart"
      method="post">

<input type="hidden"
       name="menuId"
       value="<%= item.getMenuId()%>">
       
       

<button class="remove-btn">
 Remove
</button>

</form>

    </div>

</div>


</div>

<%
}

double discount = total * 0.10;
double gst = total * 0.05;
double delivery = 40;

double grandTotal =
total - discount + gst + delivery;
%>

<div class="bill-card">


<h2>Bill Details</h2>

<div class="bill-row">
    <span>Item Total</span>
    <span>Rs <%= String.format("%.2f",total)%></span>
</div>

<div class="bill-row">
    <span>Discount (10%)</span>
    <span>Rs - <%= String.format("%.2f",discount)%></span>
</div>

<div class="bill-row">
    <span>GST (5%)</span>
    <span>Rs <%= String.format("%.2f",gst)%></span>
</div>

<div class="bill-row">
    <span>Delivery Fee</span>
    <span>Rs 40</span>
</div>

<hr>

<div class="grand-total">
    <span>Grand Total</span>
    <span>Rs
       <%= String.format("%.2f", grandTotal) %>
    </span>
</div>

<form action="payment.jsp" method="post">

    <input
        type="hidden"
        name="amount"
        value="<%=grandTotal%>">

    <button class="checkout-btn">
        Proceed To Payment 
    </button>

</form>


</div>

<%
}else{
%>




<div class="empty-cart">

    <h2>Your Cart Is Empty</h2>

    <a href="restaurants"
       class="checkout-btn">
        Browse Restaurants
    </a>



</div>

<%
}
%>

</div>

</body>
</html>
