//package com.hotelmanagement.controller;
//
//import com.hotelmanagement.service.impl.ReportServiceImpl;
//import com.hotelmanagement.service.interfaces.ReportService;
//
//import jakarta.servlet.ServletException;
//import jakarta.servlet.annotation.WebServlet;
//import jakarta.servlet.http.*;
//
//import java.io.IOException;
//
//@WebServlet("/admin/reports")
//public class AdminReportServlet extends HttpServlet {
//
//    private final ReportService reportService =
//            new ReportServiceImpl();
//
//    @Override
//    protected void doGet(
//            HttpServletRequest request,
//            HttpServletResponse response)
//            throws ServletException, IOException {
//
//        request.setAttribute(
//                "totalRooms",
//                reportService.getTotalRooms());
//
//        request.setAttribute(
//                "availableRooms",
//                reportService.getAvailableRooms());
//
//        request.setAttribute(
//                "bookedRooms",
//                reportService.getBookedRooms());
//
//        request.setAttribute(
//                "totalCustomers",
//                reportService.getTotalCustomers());
//
//        request.setAttribute(
//                "totalBookings",
//                reportService.getTotalBookings());
//
//        request.setAttribute(
//                "totalPaidRevenue",
//                reportService.getTotalPaidRevenue());
//
//        request.getRequestDispatcher(
//                        "/WEB-INF/views/admin/admin-reports.jsp")
//                .forward(request, response);
//    }
//}