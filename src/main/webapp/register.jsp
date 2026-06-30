<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>FoodHub Register</title>

<link rel="stylesheet" href="css/auth.css">

<link href="https://fonts.googleapis.com/css2?family=Poppins:wght@300;400;500;600;700&display=swap" rel="stylesheet">

<link rel="stylesheet"
href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.2/css/all.min.css">
</head>
<body>

<body>

<div class="register-page">

    <div class="register-card">

        <div class="login-logo">
            <h1 class="logo">
                Crave<span>X</span>
            </h1>
        </div>

        <div class="login-header">

            <div class="premium-badge">
<i class="fa-solid fa-user-group"></i>
Join 10,000+ Happy Food Lovers
</div>

            <h1>Create Account</h1>

            <p>
                Create your account and start enjoying fast delivery,
                fresh meals and everyday value.
            </p>

        </div>

        <form action="register" method="post">

            <div class="form-grid">

                <div class="form-group">

                    <label>Username</label>

                    <div class="input-box">
                        <i class="fa-solid fa-user"></i>
                        <input
                            type="text"
                            name="username"
                            placeholder="Enter username"
                            required>
                    </div>

                </div>

                <div class="form-group">

                    <label>Email Address</label>

                    <div class="input-box">
                        <i class="fa-solid fa-envelope"></i>
                        <input
                            type="email"
                            name="email"
                            placeholder="Enter email"
                            required>
                    </div>

                </div>

                <div class="form-group">

                    <label>Phone Number</label>

                    <div class="input-box">
                        <i class="fa-solid fa-phone"></i>
                        <input
                            type="text"
                            name="phone"
                            placeholder="Enter phone number"
                            required>
                    </div>

                </div>

                <div class="form-group">

                    <label>Address</label>

                    <div class="input-box">
                        <i class="fa-solid fa-location-dot"></i>
                        <input
                            type="text"
                            name="address"
                            placeholder="Enter address"
                            required>
                    </div>

                </div>

                <div class="form-group">

                    <label>Password</label>

                    <div class="input-box">
                        <i class="fa-solid fa-lock"></i>
                        <input
                            type="password"
                            name="password"
                            placeholder="Create password"
                            required>
                    </div>

                </div>

                <div class="form-group">

                    <label>Confirm Password</label>

                    <div class="input-box">
                        <i class="fa-solid fa-shield-halved"></i>
                        <input
                            type="password"
                            name="confirmPassword"
                            placeholder="Confirm password"
                            required>
                    </div>

                </div>

            </div>

            <button
                type="submit"
                class="register-btn">

                Create Account
                <span>→</span>

            </button>

        </form>

        <div class="login-footer">

            Already have an account?

            <a href="login.jsp">

                Login

            </a>

        </div>

    </div>

</div>

</body>

</body>
</html>