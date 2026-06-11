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
//@WebServlet("/admin/room/edit")
//public class EditRoomServlet extends HttpServlet {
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
//        Long roomId =
//                Long.parseLong(
//                        request.getParameter("id"));
//
//        Room room =
//                roomService.getRoom(roomId);
//
//        request.setAttribute(
//                "room",
//                room);
//
//        request.getRequestDispatcher(
//                        "/WEB-INF/views/admin/edit-room.jsp")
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
//        room.setRoomId(
//                Long.parseLong(
//                        request.getParameter("roomId")));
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
//        roomService.updateRoom(room);
//
//        response.sendRedirect(
//                request.getContextPath()
//                        + "/admin/rooms");
//    }
//}