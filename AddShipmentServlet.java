package com.shipment.servlet;

import java.io.IOException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import com.shipment.dao.ShipmentDAOImpl;
import com.shipment.model.Shipment;

@WebServlet("/addShipment")
public class AddShipmentServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        Shipment s = new Shipment(
                request.getParameter("sender"),
                request.getParameter("receiver"),
                request.getParameter("origin"),
                request.getParameter("destination")
        );

        new ShipmentDAOImpl().addShipment(s);
        response.sendRedirect("viewShipments");
    }
}