<%@ page import="com.phonecomparison.Phone" %>

<!DOCTYPE html>

<html>
<head>

<meta charset="UTF-8">

<title>Comparison Result</title>

</head>

<body>

<h2>Phone Comparison Result</h2>

<%

Phone p1 = (Phone)request.getAttribute("phone1");

Phone p2 = (Phone)request.getAttribute("phone2");

%>

<h3>Phone 1</h3>

<pre>

<%= (p1 != null)
? p1.displayPhone()
: "Phone 1 Not Found" %>

</pre>

<h3>Phone 2</h3>

<pre>

<%= (p2 != null)
? p2.displayPhone()
: "Phone 2 Not Found" %>

</pre>

<a href="index.jsp">

Back

</a>

</body>
</html>