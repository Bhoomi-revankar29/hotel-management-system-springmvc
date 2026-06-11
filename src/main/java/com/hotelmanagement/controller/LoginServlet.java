//package com.hotelmanagement.controller;
//
//import com.hotelmanagement.dto.LoginDTO;
//import com.hotelmanagement.model.User;
//import com.hotelmanagement.service.impl.UserServiceImpl;
//import com.hotelmanagement.service.interfaces.UserService;
//
//import jakarta.servlet.ServletException;
//import jakarta.servlet.annotation.WebServlet;
//import jakarta.servlet.http.HttpServlet;
//import jakarta.servlet.http.HttpServletRequest;
//import jakarta.servlet.http.HttpServletResponse;
//import jakarta.servlet.http.HttpSession;
//
//import java.io.IOException;
//
//@WebServlet("/login")
//public class LoginServlet extends HttpServlet {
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
//                        "/WEB-INF/views/login.jsp")
//                .forward(request, response);
//    }
//
//    @Override
//    protected void doPost(
//            HttpServletRequest request,
//            HttpServletResponse response)
//            throws ServletException, IOException {
//
//        try {
//
//            System.out.println(
//                    "EMAIL = "
//                            + request.getParameter("email"));
//
//            System.out.println(
//                    "PASSWORD = "
//                            + request.getParameter("password"));
//
//            LoginDTO dto = new LoginDTO();
//
//            dto.setEmail(
//                    request.getParameter("email"));
//
//            dto.setPassword(
//                    request.getParameter("password"));
//
//            User user =
//                    userService.login(dto);
//
//            HttpSession session =
//                    request.getSession(true);
//
//            session.setAttribute(
//                    "loggedInUser",
//                    user);
//
//            session.setAttribute(
//                    "role",
//                    user.getRole().getRoleName());
//
//            String role =
//                    user.getRole().getRoleName();
//
//            System.out.println(
//                    "LOGIN SUCCESS : "
//                            + role);
//
//            if ("ADMIN".equalsIgnoreCase(role)) {
//
//                response.sendRedirect(
//                        request.getContextPath()
//                                + "/admin/dashboard");
//
//            } else if ("RECEPTIONIST".equalsIgnoreCase(role)) {
//
//                response.sendRedirect(
//                        request.getContextPath()
//                                + "/receptionist/dashboard");
//
//            } else {
//
//                response.sendRedirect(
//                        request.getContextPath()
//                                + "/customer/dashboard");
//            }
//
//        } catch (Exception e) {
//
//            e.printStackTrace();
//
//            request.setAttribute(
//                    "error",
//                    e.getMessage());
//
//            request.getRequestDispatcher(
//                            "/WEB-INF/views/login.jsp")
//                    .forward(request, response);
//        }
//    }
//}