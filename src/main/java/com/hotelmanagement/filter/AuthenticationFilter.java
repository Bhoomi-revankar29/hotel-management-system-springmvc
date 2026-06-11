package com.hotelmanagement.filter;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

@WebFilter("/*")
public class AuthenticationFilter implements Filter {

    @Override
    public void doFilter(
            ServletRequest request,
            ServletResponse response,
            FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest req =
                (HttpServletRequest) request;

        HttpServletResponse resp =
                (HttpServletResponse) response;

        String uri =
                req.getRequestURI();

        HttpSession session =
                req.getSession(false);

        System.out.println("================================");
        System.out.println("URI = " + uri);
        System.out.println("SESSION = " + session);

        boolean loggedIn =
                session != null
                        && session.getAttribute("loggedInUser") != null;

        if (session != null) {

            System.out.println(
                    "ROLE = " +
                            session.getAttribute("role"));

            System.out.println(
                    "USER = " +
                            session.getAttribute("loggedInUser"));
        }

        boolean publicPage =
                uri.endsWith("/")
                        || uri.contains("index.jsp")
                        || uri.contains("/spring/")
                        || uri.endsWith("/login")
                        || uri.endsWith("/register")
                        || uri.contains("/assets/")
                        || uri.endsWith(".css")
                        || uri.endsWith(".js")
                        || uri.endsWith(".png")
                        || uri.endsWith(".jpg");

        if (publicPage) {

            System.out.println("PUBLIC PAGE");

            chain.doFilter(request, response);
            return;
        }

        if (!loggedIn) {

            System.out.println("NOT LOGGED IN -> REDIRECT LOGIN");

            resp.sendRedirect(
                    req.getContextPath()
                            + "/login");

            return;
        }

        String role =
                (String) session.getAttribute("role");

        System.out.println("CURRENT ROLE = " + role);

        if (uri.contains("/admin/")
                && !"ADMIN".equalsIgnoreCase(role)) {

            System.out.println("ADMIN ACCESS DENIED");

            resp.sendError(
                    HttpServletResponse.SC_FORBIDDEN);

            return;
        }

        if (uri.contains("/receptionist/")
                && !"RECEPTIONIST".equalsIgnoreCase(role)) {

            System.out.println("RECEPTIONIST ACCESS DENIED");

            resp.sendError(
                    HttpServletResponse.SC_FORBIDDEN);

            return;
        }

        if (uri.contains("/customer/")
                && !"CUSTOMER".equalsIgnoreCase(role)) {

            System.out.println("CUSTOMER ACCESS DENIED");

            resp.sendError(
                    HttpServletResponse.SC_FORBIDDEN);

            return;
        }

        System.out.println("ACCESS GRANTED");

        chain.doFilter(request, response);
    }
}