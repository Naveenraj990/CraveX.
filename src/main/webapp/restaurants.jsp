<%@ page import="java.util.List" %>
<%@ page import="com.Firstapp.model.Restaurant" %>
<%@ page import="com.Firstapp.model.User" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>CraveX</title>

<link rel="stylesheet" href="css/style.css">

<link href="https://fonts.googleapis.com/css2?family=Poppins:wght@300;400;500;600;700&display=swap" rel="stylesheet">

<link rel="stylesheet"
href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.2/css/all.min.css">
</head>
<body>
<%
User user =
(User)session.getAttribute("user");
%>

<!-- Navbar -->

<div class="navbar">

    <h1 class="logo">

Crave<span>X</span>

</h1>

    <div class="nav-links">

        <a href="restaurants">
            Home
        </a>

        <a href="#">
            Offers
        </a>

        <a href="orderHistory">
            Orders
        </a>
        

    </div>

  <div class="nav-right">

    <form action="searchRestaurant" method="get" class="search-form">

    <input
        type="text"
        name="keyword"
        placeholder="Search restaurants, cuisines, food..."
        required>

    <button type="submit">
    Search
    </button>

</form>



   <%
User loggedUser =
(User)session.getAttribute("user");
%>

<% if(loggedUser == null){ %>

    <a href="login.jsp">Login</a>

<% } else { %>

  <a href="account.jsp"
   class="welcome-user">

   Hi, <%= loggedUser.getUsername() %>

</a>

    <a href="logout">Logout</a>

<% } %>

    <a href="cart.jsp">
        Cart 
    </a>

</div>

</div>

<!-- Hero Section -->

<div class="hero">

    <div class="hero-content">

        <span class="hero-badge">
           Premium Food &#8226; Fast Delivery &#8226; Everyday Value
        </span>

        <h1>
            Luxury Taste.<br>
            Everyday Value.
        </h1>

        <h3>Feed Every Craving.</h3>

        <p>
            Discover your favorite restaurants, order delicious meals,
            and get them delivered to your doorstep in minutes.
        </p>

        <div class="hero-buttons">

            <a href="restaurants" class="primary-btn">
                Order Now
            </a>

            <a href="#restaurants" class="secondary-btn">
                Explore Menu
            </a>

        </div>

    </div>

</div>

<!-- Restaurants Section -->

<div class="container">

    <h2 class="section-title">
        Popular Restaurants
    </h2>

    <div class="restaurant-grid">

  <%
List<Restaurant> restaurants =
(List<Restaurant>)request.getAttribute("restaurants");

if(restaurants == null){
restaurants =
(List<Restaurant>)session.getAttribute("restaurants");
}

if(restaurants != null && restaurants.isEmpty()){
%>

<div class="empty-search">

    <h2> No Restaurants Found</h2>

    <p>
        We couldn't find any restaurant, cuisine or food matching your search.
    </p>

    <a href="restaurants">
         Browse All Restaurants
    </a>

</div>

<%
}
else if(restaurants != null){


for(Restaurant r : restaurants){


%>

<div class="restaurant-card">


<a href="menu?restaurantId=<%=r.getRestaurantId()%>"
   class="restaurant-link">

    <img
        class="restaurant-image"
        src="<%=r.getImageURL()%>">

    <div class="restaurant-info">

        <h2>
            <%=r.getName()%>
        </h2>

        <p>
            Cuisine :
            <%=r.getCuisineType()%>
        </p>

        <p>
            * <%=r.getRating()%>
        </p>

        <span class="delivery-tag">
            <%=r.getDeliveryTime()%> mins
        </span>

    </div>

</a>


</div>

<%
}
}
%>

    

    </div>

</div>

<footer class="footer">

<div class="footer-container">

<div class="footer-box">

<h2 class="footer-logo">
Crave<span>X</span>
</h2>

<p>
Luxury Taste. Everyday Value.
</p>

</div>

<div class="footer-box">

<h3>Quick Links</h3>

<a href="#">Home</a>

<a href="#">Restaurants</a>

<a href="#">Offers</a>

<a href="#">Orders</a>

</div>

<div class="footer-box">

<h3>Support</h3>

<a href="#">Contact Us</a>

<a href="#">Help Center</a>

<a href="#">Privacy Policy</a>

<a href="#">Terms & Conditions</a>

</div>

<div class="footer-box">

    <h3>Contact</h3>

    <p><i class="fa-solid fa-location-dot"></i> Chennai, India</p>

    <p><i class="fa-solid fa-phone"></i> +91 9876543210</p>

    <p><i class="fa-solid fa-envelope"></i> support@cravex.com</p>

</div>

</div>

<hr>

<div class="copyright">

© 2026 CraveX. All Rights Reserved.

</div>

</footer>

</body>
</html>