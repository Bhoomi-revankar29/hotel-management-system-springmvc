//package com.hotelmanagement.controller;
//
//import com.hotelmanagement.service.impl.RoomServiceImpl;
//import com.hotelmanagement.service.interfaces.RoomService;
//
//import jakarta.servlet.ServletException;
//import jakarta.servlet.annotation.WebServlet;
//import jakarta.servlet.http.*;
//
//import java.io.IOException;
//
//@WebServlet("/customer/room-list")
//public class CustomerRoomListServlet
//        extends HttpServlet {
//
//    private final RoomService roomService =
//            new RoomServiceImpl();
//
//    @Override
//    protected void doGet(
//            HttpServletRequest request,
//            HttpServletResponse response)
//            throws ServletException, IOException {
//
//        request.setAttribute(
//                "rooms",
//                roomService.getAvailableRooms());
//
//        request.getRequestDispatcher(
//                        "/WEB-INF/views/customer/customer-room-list.jsp")
//                .forward(request, response);
//    }
//}