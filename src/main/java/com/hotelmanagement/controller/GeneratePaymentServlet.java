//package com.hotelmanagement.controller;
//
//import com.hotelmanagement.service.impl.PaymentServiceImpl;
//import com.hotelmanagement.service.interfaces.PaymentService;
//
//import jakarta.servlet.ServletException;
//import jakarta.servlet.annotation.WebServlet;
//import jakarta.servlet.http.*;
//
//import java.io.IOException;
//
//@WebServlet("/receptionist/payment/generate")
//public class GeneratePaymentServlet extends HttpServlet {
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
//        request.setAttribute(
//                "bookingId",
//                request.getParameter("bookingId"));
//
//        request.getRequestDispatcher(
//                        "/WEB-INF/views/receptionist/generate-payment.jsp")
//                .forward(request, response);
//    }
//
//    @Override
//    protected void doPost(
//            HttpServletRequest request,
//            HttpServletResponse response)
//            throws IOException {
//
//        Long bookingId =
//                Long.parseLong(request.getParameter("bookingId"));
//
//        String paymentMethod =
//                request.getParameter("paymentMethod");
//
//        paymentService.generatePayment(
//                bookingId,
//                paymentMethod);
//
//        response.sendRedirect(
//                request.getContextPath()
//                        + "/receptionist/bookings");
//    }
//}