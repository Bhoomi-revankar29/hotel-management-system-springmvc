//package com.hotelmanagement.controller;
//
//import com.hotelmanagement.model.Payment;
//import com.hotelmanagement.service.impl.PaymentServiceImpl;
//import com.hotelmanagement.service.interfaces.PaymentService;
//
//import jakarta.servlet.ServletException;
//import jakarta.servlet.annotation.WebServlet;
//import jakarta.servlet.http.*;
//
//import java.io.IOException;
//import java.util.List;
//
//@WebServlet("/receptionist/payments")
//public class ViewPaymentsServlet extends HttpServlet {
//
//    private final PaymentService paymentService =
//            new PaymentServiceImpl();
//
//    @Override
//    protected void doGet(
//            HttpServletRequest request,
//            HttpServletResponse response)
//            throws ServletException, IOException {
//
//        List<Payment> payments =
//                paymentService.getAllPayments();
//
//        request.setAttribute(
//                "payments",
//                payments);
//
//        request.getRequestDispatcher(
//                        "/WEB-INF/views/receptionist/payments.jsp")
//                .forward(request, response);
//    }
//}