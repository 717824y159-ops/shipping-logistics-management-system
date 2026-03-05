package com.shipment.servlet;

import java.io.IOException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import com.shipment.dao.ShipmentDAOImpl;

@WebServlet("/deleteShipment")
public class DeleteShipmentServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        int id = Integer.parseInt(request.getParameter("id"));
        new ShipmentDAOImpl().deleteShipment(id);
        response.sendRedirect("viewShipments");
    }
}