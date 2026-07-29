<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Add Coffee</title>

<style>
body {
    background-color: #F5E6D3;
    font-family: Arial;
    display: flex;
    justify-content: center;
    padding-top: 50px;
}

.form-box {
    background-color: white;
    padding: 30px;
    border-radius: 10px;
    width: 350px;
    box-shadow: 0px 5px 15px rgba(0,0,0,0.3);
}

h2 {
    text-align: center;
    color: #4B2E2B;
}

input {
    width: 100%;
    padding: 8px;
    margin: 8px 0;
    border-radius: 5px;
    border: 1px solid #C4A484;
}

button {
    background-color: #8B5E3C;
    color: white;
    border: none;
    padding: 10px;
    width: 100%;
    border-radius: 5px;
    cursor: pointer;
}

button:hover {
    background-color: #6F4E37;
}
</style>
</head>
<body>

<div class="form-box">
    <h2>Add Coffee</h2>

    <form action="saveCoffee" method="post">
        <input type="text" name="coffeeName" placeholder="Coffee Name" required />
        <input type="number" name="price" placeholder="Price" required />
        <input type="text" name="type" placeholder="Type (Hot/Cold)" required />
        <input type="number" name="quantity" placeholder="Quantity" required />
        <button type="submit">Save Coffee</button>
    </form>

    <br>
    <a href="dashboard">Back</a>
</div>

</body>
</html>