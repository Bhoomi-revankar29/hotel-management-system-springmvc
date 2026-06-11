//package com.hotelmanagement.controller;
//
//import com.hotelmanagement.service.impl.PaymentServiceImpl;
//import com.hotelmanagement.service.interfaces.PaymentService;
//
//import jakarta.servlet.annotation.WebServlet;
//import jakarta.servlet.http.*;
//
//import java.io.IOException;
//
//@WebServlet("/receptionist/payment/accept")
//public class AcceptPaymentServlet extends HttpServlet {
//
//    private final PaymentService paymentService =
//            new PaymentServiceImpl();
//
//    @Override
//    protected void doGet(
//            HttpServletRequest request,
//            HttpServletResponse response)
//            throws IOException {
//
//        Long paymentId =
//                Long.parseLong(
//                        request.getParameter("id"));
//
//        paymentService.acceptPayment(paymentId);
//
//        response.sendRedirect(
//                request.getContextPath()
//                        + "/receptionist/payments");
//    }
//}