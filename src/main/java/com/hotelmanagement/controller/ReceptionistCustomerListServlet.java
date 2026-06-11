//package com.hotelmanagement.controller;
//
//import com.hotelmanagement.model.User;
//import com.hotelmanagement.service.impl.UserServiceImpl;
//import com.hotelmanagement.service.interfaces.UserService;
//
//import jakarta.servlet.ServletException;
//import jakarta.servlet.annotation.WebServlet;
//import jakarta.servlet.http.HttpServlet;
//import jakarta.servlet.http.HttpServletRequest;
//import jakarta.servlet.http.HttpServletResponse;
//
//import java.io.IOException;
//import java.util.List;
//
//@WebServlet("/receptionist/customers")
//public class ReceptionistCustomerListServlet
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
//        List<User> users =
//                userService.getAllUsers();
//
//        request.setAttribute(
//                "users",
//                users);
//
//        request.getRequestDispatcher(
//                        "/WEB-INF/views/receptionist/customer-list.jsp")
//                .forward(request, response);
//    }
//}