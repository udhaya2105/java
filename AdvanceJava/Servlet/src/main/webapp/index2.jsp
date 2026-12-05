<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>

<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<style>
body {
    background-color: lightblue;

}
h1{
color:blue;
}

form {
    background-color:gray;
    padding: 30px;
    width: 400px;
    border-radius: 15px;
}

label {
    color:blue;
    font-size: 20px;
}

input[type="text"] {
    background-color: lightyellow;
    color: blue;
    padding: 10px;
    border: 2px solid blue;
    border-radius: 5px;
}

input::placeholder {
    color:blue;
}

select {
    background-color:white;
    color:blue;
    padding: 10px;
    border:2px solid blue;
    border-radius: 5px;
}

input[type="submit"] {
    background-color: blue;
    color: white;
    padding: 10px 20px;
    border: none;
    border-radius: 5px;
}
</style>
</head>
<body>
<h1 align="center">Calculator!</h1>
<form action="addd" method="post">
<label>Num1:</label>
<input type="text" placeholder="Enter num1" name="num1">
<br><br>
<label>Num2:</label>
<input type="text" placeholder="Enter num2" name="num2">
<br><br>
<select name="operation">
<option value="add">Addition</option>
<option value="sub">Subtraction</option>
<option value="mul">Multiplication</option>
<option value="div">Division</option>
</select>
<br><br>
<input type="submit" value="Calculate">
</form>
</body>
</html>