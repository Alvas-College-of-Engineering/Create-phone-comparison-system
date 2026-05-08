<%@ page language="java"
contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8"%>

<!DOCTYPE html>

<html>
<head>

<meta charset="UTF-8">

<title>Phone Comparison System</title>

<style>

body{
font-family:Arial;
background:#f4f4f4;
padding:40px;
}

.container{
background:white;
padding:20px;
width:450px;
margin:auto;
border-radius:10px;
box-shadow:0 0 10px gray;
}

input{
width:100%;
padding:10px;
margin-top:10px;
}

button{
padding:10px;
margin-top:15px;
width:100%;
background:#007bff;
color:white;
border:none;
}

</style>

</head>

<body>

<div class="container">

<h2>Phone Comparison System</h2>

<h4>Available Models For Comparison:</h4>

<ul>
<li>Galaxy S24</li>
<li>iPhone 15</li>
<li>OnePlus 12</li>
<li>Oppo k13</li>
</ul>

<form action="compare" method="post">

<input type="text"
name="phone1"
placeholder="Enter Phone 1 Model">

<input type="text"
name="phone2"
placeholder="Enter Phone 2 Model">

<button type="submit">

Compare Phones

</button>

</form>

</div>

</body>
</html>