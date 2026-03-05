package com.shipment.servlet;

import java.io.IOException;
import java.util.List;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import com.shipment.dao.ShipmentDAOImpl;
import com.shipment.model.Shipment;

@WebServlet("/searchShipment")
public class SearchShipmentServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws IOException, ServletException {

        String keyword = request.getParameter("keyword");
        List<Shipment> list = new ShipmentDAOImpl().searchShipment(keyword);
        request.setAttribute("shipmentList", list);
        RequestDispatcher rd = request.getRequestDispatcher("view/view_shipments.jsp");
        rd.forward(request, response);
    }
}