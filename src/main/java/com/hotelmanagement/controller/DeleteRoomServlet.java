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
//@WebServlet("/admin/room/delete")
//public class DeleteRoomServlet extends HttpServlet {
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
//        roomService.deleteRoom(roomId);
//
//        response.sendRedirect(
//                request.getContextPath()
//                        + "/admin/rooms");
//    }
//}