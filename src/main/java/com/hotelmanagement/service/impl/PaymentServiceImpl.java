package com.hotelmanagement.service.impl;

import com.hotelmanagement.model.Booking;
import com.hotelmanagement.model.Payment;
import com.hotelmanagement.repository.interfaces.BookingRepository;
import com.hotelmanagement.repository.interfaces.PaymentRepository;
import com.hotelmanagement.service.interfaces.PaymentService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class PaymentServiceImpl
        implements PaymentService {

    @Autowired
    private PaymentRepository paymentRepository;

    @Autowired
    private BookingRepository bookingRepository;

    @Override
    public void generatePayment(
            Long bookingId,
            String paymentMethod) {

        Booking booking =
                bookingRepository.findById(bookingId);

        if (booking == null) {
            throw new RuntimeException("Booking not found");
        }

        Payment existingPayment =
                paymentRepository.findByBookingId(bookingId);

        if (existingPayment != null) {
            throw new RuntimeException("Payment already generated for this booking");
        }

        Payment payment = new Payment();

        payment.setBooking(booking);
        payment.setAmount(booking.getTotalAmount());
        payment.setPaymentMethod(paymentMethod);
        payment.setPaymentStatus("PENDING");

        paymentRepository.save(payment);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Payment> getAllPayments() {
        return paymentRepository.findAll();
    }

    @Override
    public void acceptPayment(Long paymentId) {

        Payment payment =
                paymentRepository.findById(paymentId);

        if (payment == null) {
            throw new RuntimeException("Payment not found");
        }

        payment.setPaymentStatus("PAID");

        paymentRepository.update(payment);
    }
}