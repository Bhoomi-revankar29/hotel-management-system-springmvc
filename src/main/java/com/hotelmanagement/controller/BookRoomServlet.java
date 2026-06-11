//package com.hotelmanagement.controller;
//
//import com.hotelmanagement.model.Booking;
//import com.hotelmanagement.model.Room;
//import com.hotelmanagement.model.User;
//import com.hotelmanagement.service.impl.BookingServiceImpl;
//import com.hotelmanagement.service.impl.RoomServiceImpl;
//import com.hotelmanagement.service.interfaces.BookingService;
//import com.hotelmanagement.service.interfaces.RoomService;
//
//import jakarta.servlet.ServletException;
//import jakarta.servlet.annotation.WebServlet;
//import jakarta.servlet.http.*;
//
//import java.io.IOException;
//import java.math.BigDecimal;
//import java.time.LocalDate;
//import java.time.temporal.ChronoUnit;
//
//@WebServlet("/customer/book-room")
//public class BookRoomServlet extends HttpServlet {
//
//    private final RoomService roomService =
//            new RoomServiceImpl();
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
//        Long roomId =
//                Long.parseLong(
//                        request.getParameter("roomId"));
//
//        Room room =
//                roomService.getRoom(roomId);
//
//        request.setAttribute("room", room);
//
//        request.getRequestDispatcher(
//                        "/WEB-INF/views/customer/book-room.jsp")
//                .forward(request, response);
//    }
//
//    @Override
//    protected void doPost(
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
//        Long roomId =
//                Long.parseLong(
//                        request.getParameter("roomId"));
//
//        LocalDate checkInDate =
//                LocalDate.parse(
//                        request.getParameter("checkInDate"));
//
//        LocalDate checkOutDate =
//                LocalDate.parse(
//                        request.getParameter("checkOutDate"));
//
//        Room room =
//                roomService.getRoom(roomId);
//
//        long days =
//                ChronoUnit.DAYS.between(
//                        checkInDate,
//                        checkOutDate);
//
//        if (days <= 0) {
//            request.setAttribute("room", room);
//            request.setAttribute(
//                    "error",
//                    "Check-out date must be after check-in date");
//
//            request.getRequestDispatcher(
//                            "/WEB-INF/views/customer/book-room.jsp")
//                    .forward(request, response);
//
//            return;
//        }
//
//        BigDecimal totalAmount =
//                room.getPricePerDay()
//                        .multiply(
//                                BigDecimal.valueOf(days));
//
//        Booking booking = new Booking();
//
//        booking.setUser(user);
//        booking.setRoom(room);
//        booking.setCheckInDate(checkInDate);
//        booking.setCheckOutDate(checkOutDate);
//        booking.setTotalAmount(totalAmount);
//        booking.setBookingStatus("CONFIRMED");
//
//        bookingService.createBooking(booking);
//
//        room.setStatus("BOOKED");
//        roomService.updateRoom(room);
//
//        response.sendRedirect(
//                request.getContextPath()
//                        + "/customer/my-bookings");
//    }
//}