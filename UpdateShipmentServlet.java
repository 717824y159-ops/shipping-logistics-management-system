package com.shipment.servlet;

import java.io.IOException;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import com.shipment.dao.ShipmentDAOImpl;
import com.shipment.model.Shipment;

@WebServlet("/updateShipment")
public class UpdateShipmentServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws IOException, ServletException {

        int id = Integer.parseInt(request.getParameter("id"));
        Shipment s = new ShipmentDAOImpl().getShipmentById(id);
        request.setAttribute("shipment", s);
        RequestDispatcher rd = request.getRequestDispatcher("view/update_shipment.jsp");
        rd.forward(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        Shipment s = new Shipment(
                Integer.parseInt(request.getParameter("shipmentid")),
                request.getParameter("sender"),
                request.getParameter("receiver"),
                request.getParameter("origin"),
                request.getParameter("destination")
        );

        new ShipmentDAOImpl().updateShipment(s);
        response.sendRedirect("viewShipments");
    }
}