package com.phonecomparison;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/compare")

public class CompareServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)

            throws ServletException, IOException {

        String model1 =
                request.getParameter("phone1");

        String model2 =
                request.getParameter("phone2");

        PhoneStore store = new PhoneStore();

        Phone phone1 = store.findPhone(model1);

        Phone phone2 = store.findPhone(model2);

        request.setAttribute("phone1", phone1);

        request.setAttribute("phone2", phone2);

        request.getRequestDispatcher("result.jsp")
                .forward(request, response);
    }
}