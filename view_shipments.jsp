<%@ page import="java.util.*,com.shipment.model.Shipment" %>
<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>View Shipments</title>
    <link rel="stylesheet" href="../css/style.css">
</head>
<body>

<h2>Shipment List</h2>

<table>
<tr>
    <th>ID</th>
    <th>Sender</th>
    <th>Receiver</th>
    <th>Origin</th>
    <th>Destination</th>
    <th>Action</th>
</tr>

<%
List<Shipment> list = (List<Shipment>)request.getAttribute("shipmentList");
if(list != null){
    for(Shipment s : list){
%>

<tr>
    <td><%= s.getShipmentId() %></td>
    <td><%= s.getSender() %></td>
    <td><%= s.getReceiver() %></td>
    <td><%= s.getOrigin() %></td>
    <td><%= s.getDestination() %></td>
    <td>
        <a href="../updateShipment?id=<%= s.getShipmentId() %>">Update</a> |
        <a href="../deleteShipment?id=<%= s.getShipmentId() %>">Delete</a>
    </td>
</tr>

<%
    }
}
%>

</table>

<br>
<a href="index.jsp">Back</a>

</body>
</html>