package com.hotelmanagement.springcontroller;

import com.hotelmanagement.service.interfaces.BookingService;
import com.hotelmanagement.service.interfaces.PaymentService;
import com.hotelmanagement.service.interfaces.RoomService;
import com.hotelmanagement.service.interfaces.UserService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class ReceptionistSpringController {

    @Autowired
    private UserService userService;

    @Autowired
    private RoomService roomService;

    @Autowired
    private BookingService bookingService;

    @Autowired
    private PaymentService paymentService;

    @GetMapping("/receptionist/dashboard")
    public String receptionistDashboard() {
        return "receptionist/receptionist-dashboard";
    }

    @GetMapping("/receptionist/customers")
    public String viewCustomers(Model model) {
        model.addAttribute("users", userService.getAllUsers());
        return "receptionist/customer-list";
    }

    @GetMapping("/receptionist/available-rooms")
    public String availableRooms(Model model) {
        model.addAttribute("rooms", roomService.getAvailableRooms());
        return "receptionist/available-rooms";
    }

    @GetMapping("/receptionist/bookings")
    public String viewBookings(Model model) {
        model.addAttribute("bookings", bookingService.getAllBookings());
        return "receptionist/bookings";
    }

    @GetMapping("/receptionist/booking/checkin")
    public String checkIn(@RequestParam("id") Long bookingId) {
        bookingService.checkIn(bookingId);
        return "redirect:/spring/receptionist/bookings";
    }

    @GetMapping("/receptionist/booking/checkout")
    public String checkOut(@RequestParam("id") Long bookingId) {
        bookingService.checkOut(bookingId);
        return "redirect:/spring/receptionist/bookings";
    }

    @GetMapping("/receptionist/payment/generate")
    public String showGeneratePaymentForm(
            @RequestParam("bookingId") Long bookingId,
            Model model) {

        model.addAttribute("bookingId", bookingId);

        return "receptionist/generate-payment";
    }

    @PostMapping("/receptionist/payment/generate")
    public String generatePayment(
            @RequestParam("bookingId") Long bookingId,
            @RequestParam("paymentMethod") String paymentMethod) {

        paymentService.generatePayment(
                bookingId,
                paymentMethod);

        return "redirect:/spring/receptionist/payments";
    }

    @GetMapping("/receptionist/payments")
    public String viewPayments(Model model) {

        model.addAttribute(
                "payments",
                paymentService.getAllPayments());

        return "receptionist/payments";
    }

    @GetMapping("/receptionist/payment/accept")
    public String acceptPayment(
            @RequestParam("id") Long paymentId) {

        paymentService.acceptPayment(paymentId);

        return "redirect:/spring/receptionist/payments";
    }
}