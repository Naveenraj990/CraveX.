<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">

<title>Order Success</title>

<link rel="stylesheet" href="css/orderSuccess.css">

<link href="https://fonts.googleapis.com/css2?family=Poppins:wght@300;400;500;600;700&display=swap"
rel="stylesheet">

<link rel="stylesheet"
href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.2/css/all.min.css">

</head>

<body>

<div class="success-card">

   <div class="success-icon">

    <div class="icon-ring"></div>

    <div class="icon-circle">

        <i class="fa-solid fa-check"></i>

    </div>

</div>

    <h1>Order Placed Successfully!</h1>

    <h2>
        Thank you for choosing
        <span>CraveX</span>
    </h2>

    <p class="subtitle">
        Luxury Taste. Everyday Value.
    </p>

    <p class="message">
        Your order has been received and is now being prepared by the restaurant.
    </p>

    <div class="delivery-time">

        <small>Estimated Delivery</small>

        <h3>25 - 35 Minutes</h3>

    </div>

    <button type="button" class="details-btn">
        Show Order Details
    </button>

    <div id="orderDetails" class="order-details">

        <p><strong>Order ID :</strong> #CRX10245</p>

        <p><strong>Payment :</strong> Paid Online</p>

        <p><strong>Status :</strong> Preparing</p>

        <p><strong>Restaurant :</strong> CraveX Kitchen</p>

        <p><strong>Delivery Address :</strong> Your Saved Address</p>

    </div>

    <a href="restaurants" class="continue-btn">
        Continue Shopping
    </a>

</div>

<script>

document.addEventListener("DOMContentLoaded", function () {

    const button = document.querySelector(".details-btn");
    const details = document.getElementById("orderDetails");

    button.addEventListener("click", function () {

        if (details.style.display === "block") {

            details.style.display = "none";
            button.innerHTML = "Show Order Details";

        } else {

            details.style.display = "block";
            button.innerHTML = "Hide Order Details";

        }

    });

});

</script>

</body>
</html>