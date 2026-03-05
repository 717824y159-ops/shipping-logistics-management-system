<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>Home</title>
    <link rel="stylesheet" href="../css/style.css">
</head>
<body>

<h2>Shipping & Logistics Management System</h2>

<div class="container">
    <form action="add_shipment.jsp">
        <input type="submit" value="Add Shipment">
    </form>

    <form action="../viewShipments">
        <input type="submit" value="View Shipments">
    </form>

    <form action="delete_shipment.jsp">
        <input type="submit" value="Delete Shipment">
    </form>

    <form action="search_shipment.jsp">
        <input type="submit" value="Search Shipment">
    </form>
</div>

</body>
</html>