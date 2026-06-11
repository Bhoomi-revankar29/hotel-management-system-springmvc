//package com.hotelmanagement.controller;
//
//import com.hotelmanagement.model.Room;
//import com.hotelmanagement.service.impl.RoomServiceImpl;
//import com.hotelmanagement.service.interfaces.RoomService;
//
//import jakarta.servlet.ServletException;
//import jakarta.servlet.annotation.WebServlet;
//import jakarta.servlet.http.HttpServlet;
//
//import jakarta.servlet.http.HttpServletRequest;
//import jakarta.servlet.http.HttpServletResponse;
//
//import java.io.IOException;
//import java.util.List;
//
//@WebServlet("/customer/rooms")
//public class CustomerRoomsServlet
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
//        List<Room> rooms =
//                roomService.getAllRooms();
//
//        request.setAttribute(
//                "rooms",
//                rooms);
//
//        request.getRequestDispatcher(
//                        "/WEB-INF/views/customer/customer-rooms.jsp")
//                .forward(request, response);
//    }
//}