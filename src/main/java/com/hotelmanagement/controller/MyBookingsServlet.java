//package com.hotelmanagement.controller;
//
//import com.hotelmanagement.model.Booking;
//import com.hotelmanagement.model.User;
//import com.hotelmanagement.service.impl.BookingServiceImpl;
//import com.hotelmanagement.service.interfaces.BookingService;
//
//import jakarta.servlet.ServletException;
//import jakarta.servlet.annotation.WebServlet;
//import jakarta.servlet.http.*;
//
//import java.io.IOException;
//import java.util.List;
//
//@WebServlet("/customer/my-bookings")
//public class MyBookingsServlet extends HttpServlet {
//
//    private final BookingService bookingService =
//            new BookingServiceImpl();
//
//    @Override
//    protected void doGet(
//            HttpServletRequest request,
//            HttpServletResponse response)
//            throws ServletException, IOException {
//
//        HttpSession session =
//                request.getSession(false);
//
//        User user =
//                (User) session.getAttribute("loggedInUser");
//
//        List<Booking> bookings =
//                bookingService.getBookingsByUserId(
//                        user.getUserId());
//
//        request.setAttribute(
//                "bookings",
//                bookings);
//
//        request.getRequestDispatcher(
//                        "/WEB-INF/views/customer/my-bookings.jsp")
//                .forward(request, response);
//    }
//}