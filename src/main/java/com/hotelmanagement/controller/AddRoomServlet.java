//package com.hotelmanagement.controller;
//
//import com.hotelmanagement.model.Room;
//import com.hotelmanagement.service.impl.RoomServiceImpl;
//import com.hotelmanagement.service.interfaces.RoomService;
//
//import jakarta.servlet.ServletException;
//import jakarta.servlet.annotation.WebServlet;
//import jakarta.servlet.http.*;
//
//import java.io.IOException;
//import java.math.BigDecimal;
//
//@WebServlet("/admin/room/add")
//public class AddRoomServlet extends HttpServlet {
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
//        request.getRequestDispatcher(
//                        "/WEB-INF/views/admin/add-room.jsp")
//                .forward(request, response);
//    }
//
//    @Override
//    protected void doPost(
//            HttpServletRequest request,
//            HttpServletResponse response)
//            throws ServletException, IOException {
//
//        Room room = new Room();
//
//        room.setRoomNumber(
//                request.getParameter("roomNumber"));
//
//        room.setRoomType(
//                request.getParameter("roomType"));
//
//        room.setPricePerDay(
//                new BigDecimal(
//                        request.getParameter("price")));
//
//        room.setCapacity(
//                Integer.parseInt(
//                        request.getParameter("capacity")));
//
//        room.setStatus(
//                request.getParameter("status"));
//
//        roomService.createRoom(room);
//
//        response.sendRedirect(
//                request.getContextPath()
//                        + "/admin/rooms");
//    }
//}