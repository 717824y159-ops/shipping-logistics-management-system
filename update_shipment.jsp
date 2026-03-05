<%@ page import="com.shipment.model.Shipment" %>
<%@ page contentType="text/html;charset=UTF-8" %>

<%
Shipment s = (Shipment)request.getAttribute("shipment");
%>

<!DOCTYPE html>
<html>
<head>
    <title>Update Shipment</title>
    <link rel="stylesheet" href="../css/style.css">
</head>
<body>

<h2>Update Shipment</h2>

<div class="container">
<form action="../updateShipment" method="post">

    <input type="hidden" name="shipmentid" value="<%= s.getShipmentId() %>">

    Sender:
    <input type="text" name="sender" value="<%= s.getSender() %>" required><br><br>

    Receiver:
    <input type="text" name="receiver" value="<%= s.getReceiver() %>" required><br><br>

    Origin:
    <input type="text" name="origin" value="<%= s.getOrigin() %>" required><br><br>

    Destination:
    <input type="text" name="destination" value="<%= s.getDestination() %>" required><br><br>

    <input type="submit" value="Update">
</form>

<br>
<a href="../viewShipments">Back</a>
</div>

</body>
</html>