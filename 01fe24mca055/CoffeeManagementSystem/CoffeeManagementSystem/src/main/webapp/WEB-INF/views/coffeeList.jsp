<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Coffee List</title>

<style>
body {
    font-family: Arial;
    background-color: #F5E6D3;
    text-align: center;
    padding: 30px;
}

h2 {
    color: #4B2E2B;
}

table {
    margin: auto;
    border-collapse: collapse;
    width: 80%;
}

th {
    background-color: #8B5E3C;
    color: white;
    padding: 10px;
}

td {
    padding: 10px;
    border: 1px solid #C4A484;
}

tr:nth-child(even) {
    background-color: #EFE1D1;
}

a {
    color: #8B5E3C;
    text-decoration: none;
    font-weight: bold;
}

a:hover {
    color: #4B2E2B;
}
</style>
</head>
<body>

<h2>Coffee List</h2>

<table>
<tr>
    <th>ID</th>
    <th>Name</th>
    <th>Price</th>
    <th>Type</th>
    <th>Quantity</th>
    <th>Action</th>
</tr>

<c:forEach var="c" items="${coffeeList}">
<tr>
    <td>${c.id}</td>
    <td>${c.coffeeName}</td>
    <td>${c.price}</td>
    <td>${c.type}</td>
    <td>${c.quantity}</td>
    <td><a href="deleteCoffee/${c.id}">Delete</a></td>
</tr>
</c:forEach>

</table>

<br><br>
<a href="dashboard">Back to Dashboard</a>

</body>
</html>