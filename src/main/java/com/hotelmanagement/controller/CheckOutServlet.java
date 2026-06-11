//package com.hotelmanagement.controller;
//
//import com.hotelmanagement.service.impl.BookingServiceImpl;
//import com.hotelmanagement.service.interfaces.BookingService;
//
//import jakarta.servlet.annotation.WebServlet;
//import jakarta.servlet.http.*;
//
//import java.io.IOException;
//
//@WebServlet("/receptionist/booking/checkout")
//public class CheckOutServlet extends HttpServlet {
//
//    private final BookingService bookingService =
//            new BookingServiceImpl();
//
//    @Override
//    protected void doGet(
//            HttpServletRequest request,
//            HttpServletResponse response)
//            throws IOException {
//
//        Long bookingId =
//                Long.parseLong(request.getParameter("id"));
//
//        bookingService.checkOut(bookingId);
//
//        response.sendRedirect(
//                request.getContextPath()
//                        + "/receptionist/bookings");
//    }
//}