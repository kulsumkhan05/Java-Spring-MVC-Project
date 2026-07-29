<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Login</title>

<style>
body {
    margin: 0;
    font-family: Arial, sans-serif;
    background: linear-gradient(to right, #f4b78975, #ba8b68);
    display: flex;
    justify-content: center;
    align-items: center;
    height: 100vh;
}

.card {
    background-color: #F5E6D3;
    padding: 40px;
    border-radius: 10px;
    width: 300px;
    box-shadow: 0px 5px 20px rgba(0,0,0,0.4);
    text-align: center;
}

h2 {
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
    background-color: #9c816e;
}
</style>

</head>
<body>

<div class="card">
    <h2>Coffee Login</h2>

    <form action="processLogin" method="post">
        <input type="text" name="username" placeholder="Username" required />
        <input type="password" name="password" placeholder="Password" required />
        <button type="submit">Login</button>
    </form>
</div>

</body>
</html>