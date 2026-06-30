<%@ page import="java.util.List"%>
<%@ page import="com.Firstapp.model.Menu"%>
<%@ page import="com.Firstapp.cart.Cart"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Menu</title>
<link rel="stylesheet" href="css/style.css">
<link rel="stylesheet"
href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.2/css/all.min.css">

</head>

<script>

function increaseQty(btn){

    let input =
    btn.parentElement.querySelector(".qty-input");

    input.value =
    parseInt(input.value)+1;
}

function decreaseQty(btn){

    let input =
    btn.parentElement.querySelector(".qty-input");

    let value =
    parseInt(input.value);

    if(value > 1){
        input.value = value-1;
    }
}

</script>

<body>

<div class="navbar">
    <h1 class="logo">

Crave<span>X</span></h1>
</div>

<div class="container">

<div class="menu-grid">

<%
List<Menu> menuList =
(List<Menu>)request.getAttribute("menuList");

if(menuList != null){

for(Menu m : menuList){
%>

<div class="menu-card">

<img
class="food-img"
src="<%=m.getImageURL()%>">

<p class="category">
    <%=m.getCategory()%>
</p>

<h3>
    <%=m.getItemName()%>
</h3>

<p class="price">
    Rs <%=m.getPrice()%>
</p>

<p class="desc">
    <%=m.getDescription()%>
</p>

<form action="addToCart" method="post">

<input
type="hidden"
name="menuId"
value="<%=m.getMenuId()%>">

<input
type="hidden"
name="itemName"
value="<%=m.getItemName()%>">

<input
type="hidden"
name="price"
value="<%=m.getPrice()%>">

<input type="hidden"
       name="imageURL"
       value="<%=m.getImageURL()%>">

<label>Quantity</label>

<div class="quantity-box">

<button type="button"
onclick="decreaseQty(this)">-</button>

<input
type="number"
name="quantity"
value="1"
class="qty-input">

<button type="button"
onclick="increaseQty(this)">+</button>

</div>

<input
type="submit"
value="Add To Cart"
class="btn">

</form>

</div>

<%
}
}
%>

</div>

</div>
<!-- Floating Cart Button -->
<%
Cart cart =
(Cart)session.getAttribute("cart");

int cartCount = 0;

if(cart != null){
    cartCount = cart.getItems().size();
}
%>

<a href="cart.jsp" class="floating-cart">

    <i class="fa-solid fa-cart-shopping"></i>

     <span class="cart-count">
        <%=cartCount%>
    </span>

</a>


</body>
</html>