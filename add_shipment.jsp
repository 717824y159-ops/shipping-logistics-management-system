<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>Add Shipment</title>
    <link rel="stylesheet" href="../css/style.css">
</head>
<body>

<h2>Add Shipment</h2>

<div class="container">
    <form action="../addShipment" method="post">
        Sender: <input type="text" name="sender" required><br><br>
        Receiver: <input type="text" name="receiver" required><br><br>
        Origin: <input type="text" name="origin" required><br><br>
        Destination: <input type="text" name="destination" required><br><br>
        <input type="submit" value="Add">
    </form>
    <br>
    <a href="index.jsp">Back</a>
</div>

</body>
</html>