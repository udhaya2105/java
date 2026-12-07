<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<h1>Product Details</h1>
<%String Product_name="Laptop";
int Poduct_price=50000;
int Quantity=2;
String Model="HP";
%>
<table border="3" cellpadding="5" >
<tr>
<th>Poduct_price</th>
<th>Poduct_price</th>
<th>Quantity</th>
<th>Model</th>
</tr>
<tr>
<td>
<%= Product_name%>
</td>
<td>
<%=Poduct_price%>
</td>
<td>
<%=Quantity%>
</td>
<td>
<%=Model%>
</td>
</tr>


</table>
</body>
</html>