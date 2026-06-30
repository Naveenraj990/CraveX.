<%@ page language="java" contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8"%>
<%@ page import="com.Firstapp.model.User"%>

<%
User user = (User)session.getAttribute("user");

if(user == null){
response.sendRedirect("login.jsp");
return;
}
%>

<!DOCTYPE html>

<html>

<head>

<meta charset="UTF-8">

<title>Edit Profile</title>

<link rel="stylesheet" href="css/style.css">

<link rel="preconnect"
href="https://fonts.googleapis.com">

<link href="https://fonts.googleapis.com/css2?family=Poppins:wght@300;400;500;600;700&display=swap"
rel="stylesheet">

</head>

<body>

<!-- NAVBAR -->

<div class="navbar">


<h1 class="logo">

Crave<span>X</span>

</h1>

</div>

<!-- EDIT PROFILE -->

<div class="edit-container">


<div class="edit-card">

    <div class="edit-header">

        <h1>✏️ Edit Profile</h1>

        <p>
            Update your account information
        </p>

    </div>

    <form action="updateProfile"
          method="post">

        <input type="hidden"
               name="userid"
               value="<%=user.getUserid()%>">

        <div class="form-group">

            <label>
                Username
            </label>

            <input type="text"
                   name="username"
                   value="<%=user.getUsername()%>"
                   required>

        </div>

        <div class="form-group">

            <label>
                Email
            </label>

            <input type="email"
                   name="email"
                   value="<%=user.getEmail()%>"
                   required>

        </div>

        <div class="form-group">

            <label>
                Address
            </label>

            <textarea name="address"
                      required><%=user.getAddress()%></textarea>

        </div>

        <div class="button-group">

            <button type="submit"
                    class="save-btn">

                💾 Save Changes

            </button>

            <a href="account.jsp"
               class="cancel-btn">

                Cancel

            </a>

        </div>

    </form>

</div>


</div>

</body>
</html>
