<%@ page language="java"
contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8"%>

<%@ page import="com.Firstapp.model.User"%>
<%@ page import="com.Firstapp.cart.Cart"%>
<%@ page import="com.Firstapp.cart.CartItem"%>

<%
User user=(User)session.getAttribute("user");

if(user==null){
    response.sendRedirect("login.jsp");
    return;
}

Cart cart=(Cart)session.getAttribute("cart");

if(cart==null){
    response.sendRedirect("cart.jsp");
    return;
}

String amount=request.getParameter("amount");

if(amount==null)
    amount="0";

double total=0;

for(CartItem item:cart.getItems().values()){
    total+=item.getTotalPrice();
}
%>

<!DOCTYPE html>

<html>

<head>

<meta charset="UTF-8">

<title>Checkout</title>

<link rel="stylesheet"
href="css/style.css">
<script>

function showPayment(type){

document.getElementById("codSection").style.display="none";
document.getElementById("upiSection").style.display="none";
document.getElementById("cardSection").style.display="none";
document.getElementById("debitSection").style.display="none";

if(type=="cod"){
document.getElementById("codSection").style.display="block";
}

if(type=="upi"){
document.getElementById("upiSection").style.display="block";
}

if(type=="card"){
document.getElementById("cardSection").style.display="block";
}

if(type=="debit"){
document.getElementById("debitSection").style.display="block";
}

}

</script>
<script>

function validatePayment(){

    let payment =
        document.querySelector('input[name="payment"]:checked').value;

    if(payment=="UPI"){

        let upi =
            document.getElementsByName("upiId")[0].value.trim();

        if(upi==""){

            alert("Please enter your UPI ID.");

            return false;
        }

    }

    if(payment=="CARD"){

        let number =
            document.getElementsByName("cardNumber")[0].value.trim();

        let name =
            document.getElementsByName("cardName")[0].value.trim();

        let expiry =
            document.getElementById("cardExpiry").value.trim();

        let cvv =
            document.getElementById("cardCVV").value.trim();

        if(number=="" || name=="" || expiry=="" || cvv==""){

            alert("Please fill all Credit Card details.");

            return false;
        }

    }

    if(payment=="DEBIT"){

        let number =
            document.getElementsByName("debitNumber")[0].value.trim();

        let name =
            document.getElementById("debitName").value.trim();

        let expiry =
            document.getElementById("debitExpiry").value.trim();

        let cvv =
            document.getElementById("debitCVV").value.trim();

        if(number=="" || name=="" || expiry=="" || cvv==""){

            alert("Please fill all Debit Card details.");

            return false;
        }

    }

    return true;

}

</script>
</head>

<body>

<!-- NAVBAR -->

<div class="navbar">

    <h1 class="logo">

Crave<span>X</span>

</h1>

</div>


<!-- MAIN CONTAINER -->

<div class="payment-page">


    <!-- LEFT SIDE -->

    <div class="payment-left">


        <!-- ORDER SUMMARY -->

        <div class="summary-card">

            <h2>

                📦 Order Summary

            </h2>

            <%

            for(CartItem item:cart.getItems().values()){

            %>

            <div class="summary-row">

                <span>

                    <%=item.getItemName()%>

                    x<%=item.getQuantity()%>

                </span>

                <span>

                    ₹<%=item.getTotalPrice()%>

                </span>

            </div>

            <%

            }

            %>

            <hr>

            <div class="summary-total">

                <span>Total</span>

                <span>

                    ₹<%=String.format("%.2f",total)%>

                </span>

            </div>

        </div>



        <!-- COUPON -->

       



        <!-- ADDRESS -->

        <div class="address-card">

            <h3>

                📍 Delivery Address

            </h3>

            <p>

                <%=user.getAddress()%>

            </p>

            <a href="editProfile.jsp">

                Change Address

            </a>

        </div>


    </div>


    <!-- RIGHT SIDE -->

    <div class="payment-right">


        <div class="payment-card">


            <h1>

                Checkout

            </h1>

            <p>

                Complete your payment

            </p>


            <div class="amount-box">

               ₹<%=String.format("%.2f", total)%>

            </div>


           <form action="placeOrder"
             method="post"
             onsubmit="return validatePayment();">

                <input

                type="hidden"

                name="amount"

                value="<%=amount%>">


              


               <!-- COD -->

<h3 class="payment-title">Choose Payment Method</h3>

<label class="payment-option">

    <input type="radio"
           name="payment"
           value="COD"
           checked
           onclick="showPayment('cod')">

    💵 Cash On Delivery

</label>

<label class="payment-option">

    <input type="radio"
           name="payment"
           value="UPI"
           onclick="showPayment('upi')">

    📱 UPI

</label>

<label class="payment-option">

    <input type="radio"
           name="payment"
           value="CARD"
           onclick="showPayment('card')">

    💳 Credit Card

</label>

<label class="payment-option">

    <input type="radio"
           name="payment"
           value="DEBIT"
           onclick="showPayment('debit')">

    💳 Debit Card

</label>
<div id="codSection"
     class="payment-details">

    <h4>💵 Cash On Delivery</h4>

    <p>
        Pay when your order is delivered.
    </p>

</div>

<!-- UPI -->

<div id="upiSection"
     class="payment-details"
     style="display:none;">

    <h4>📱 UPI Payment</h4>

    <div class="upi-apps">

        <div class="upi-app">Google Pay</div>

        <div class="upi-app">PhonePe</div>

        <div class="upi-app">Paytm</div>

    </div>

    <input
        type="text"
        name="upiId"
        placeholder="Enter UPI ID">

</div>

<!-- CREDIT CARD -->

<div id="cardSection"
     class="payment-details"
     style="display:none;">

    <h4>💳 Credit Card</h4>

   <input type="text"
       name="cardNumber"
       placeholder="Card Number">

<input type="text"
       name="cardName"
       placeholder="Card Holder Name">

    <div class="card-row">

       <input type="text"
       id="cardExpiry"
       placeholder="MM/YY">

<input type="password"
       id="cardCVV"
       placeholder="CVV">

    </div>

</div>

<!-- DEBIT CARD -->

<div id="debitSection"
     class="payment-details"
     style="display:none;">

    <h4>💳 Debit Card</h4>

    <input type="text"
       name="debitNumber"
       placeholder="Card Number">

<input type="text"
       id="debitName"
       placeholder="Card Holder Name">

    <div class="card-row">

      <input type="text"
       id="debitExpiry"
       placeholder="MM/YY">

<input type="password"
       id="debitCVV"
       placeholder="CVV">

    </div>

</div>

<button class="pay-btn">

    Pay ₹<%=String.format("%.2f",total)%>

</button>

</form>

</div>

</div>

</div>

</body>

</html>