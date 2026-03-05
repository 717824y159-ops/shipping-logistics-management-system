<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>Delete Shipment</title>
    <link rel="stylesheet" href="../css/style.css">
</head>
<body>

<h2>Delete Shipment</h2>

<div class="container">
<form action="../deleteShipment">
    Enter Shipment ID:
    <input type="number" name="id" required>
    <br><br>
    <input type="submit" value="Delete">
</form>

<br>
<a href="index.jsp">Back</a>
</div>

</body>
</html>