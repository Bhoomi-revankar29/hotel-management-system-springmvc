package com.hotelmanagement.springcontroller;

import com.hotelmanagement.model.Booking;
import com.hotelmanagement.model.Room;
import com.hotelmanagement.model.User;
import com.hotelmanagement.service.interfaces.BookingService;
import com.hotelmanagement.service.interfaces.RoomService;

import jakarta.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

@Controller
public class CustomerSpringController {

    @Autowired
    private RoomService roomService;

    @Autowired
    private BookingService bookingService;

    @GetMapping("/customer/dashboard")
    public String customerDashboard() {

        return "customer/customer-dashboard";
    }

    @GetMapping("/customer/rooms")
    public String viewAvailableRooms(Model model) {

        model.addAttribute(
                "rooms",
                roomService.getAvailableRooms());

        return "customer/customer-rooms";
    }

    @GetMapping("/customer/book-room")
    public String showBookRoomForm(
            @RequestParam("roomId") Long roomId,
            Model model) {

        Room room =
                roomService.getRoom(roomId);

        model.addAttribute(
                "room",
                room);

        return "customer/book-room";
    }

    @PostMapping("/customer/book-room")
    public String bookRoom(
            @RequestParam("roomId") Long roomId,
            @RequestParam("checkInDate") String checkInDate,
            @RequestParam("checkOutDate") String checkOutDate,
            HttpSession session,
            Model model) {

        Room room =
                roomService.getRoom(roomId);

        User user =
                (User) session.getAttribute("loggedInUser");

        System.out.println("SESSION USER = " + user);

        if (user != null) {
            System.out.println("SESSION USER ID = " + user.getUserId());
            System.out.println("SESSION USER NAME = " + user.getFullName());
        }

        if (user == null || user.getUserId() == null) {

            model.addAttribute(
                    "error",
                    "Session expired. Please login again.");

            return "login";
        }

        LocalDate checkIn =
                LocalDate.parse(checkInDate);

        LocalDate checkOut =
                LocalDate.parse(checkOutDate);

        long days =
                ChronoUnit.DAYS.between(
                        checkIn,
                        checkOut);

        if (days <= 0) {

            model.addAttribute("room", room);
            model.addAttribute(
                    "error",
                    "Check-out date must be after check-in date");

            return "customer/book-room";
        }

        BigDecimal totalAmount =
                room.getPricePerDay()
                        .multiply(BigDecimal.valueOf(days));

        Booking booking = new Booking();

        booking.setUser(user);
        booking.setRoom(room);
        booking.setCheckInDate(checkIn);
        booking.setCheckOutDate(checkOut);
        booking.setTotalAmount(totalAmount);
        booking.setBookingStatus("CONFIRMED");

        bookingService.createBooking(booking);

        room.setStatus("BOOKED");
        roomService.updateRoom(room);

        return "redirect:/spring/customer/my-bookings";
    }

    @GetMapping("/customer/my-bookings")
    public String myBookings(
            HttpSession session,
            Model model) {

        User user =
                (User) session.getAttribute("loggedInUser");

        if (user == null || user.getUserId() == null) {

            model.addAttribute(
                    "error",
                    "Session expired. Please login again.");

            return "login";
        }

        model.addAttribute(
                "bookings",
                bookingService.getBookingsByUserId(
                        user.getUserId()));

        return "customer/my-bookings";
    }
}