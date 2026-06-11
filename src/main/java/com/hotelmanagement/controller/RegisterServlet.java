//package com.hotelmanagement.controller;
//
//import com.hotelmanagement.dto.RegisterUserDTO;
//import com.hotelmanagement.service.impl.UserServiceImpl;
//import com.hotelmanagement.service.interfaces.UserService;
//import jakarta.servlet.ServletException;
//import jakarta.servlet.annotation.WebServlet;
//import jakarta.servlet.http.*;
//
//import java.io.IOException;
//
//@WebServlet("/register")
//public class RegisterServlet
//        extends HttpServlet {
//
//    private final UserService userService =
//            new UserServiceImpl();
//
//    @Override
//    protected void doGet(
//            HttpServletRequest request,
//            HttpServletResponse response)
//            throws ServletException, IOException {
//
//        request.getRequestDispatcher(
//                        "/WEB-INF/views/register.jsp")
//                .forward(request, response);
//    }
//
//    @Override
//    protected void doPost(
//            HttpServletRequest request,
//            HttpServletResponse response)
//            throws ServletException, IOException {
//
//        RegisterUserDTO dto =
//                new RegisterUserDTO();
//
//        dto.setFullName(
//                request.getParameter("fullName"));
//
//        dto.setEmail(
//                request.getParameter("email"));
//
//        dto.setPassword(
//                request.getParameter("password"));
//
//        dto.setPhone(
//                request.getParameter("phone"));
//
//        userService.register(dto);
//
//        response.sendRedirect(
//                request.getContextPath()
//                        + "/login");
//    }
//}