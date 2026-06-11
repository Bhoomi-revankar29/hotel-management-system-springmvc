package com.hotelmanagement.service.impl;

import com.hotelmanagement.model.Booking;
import com.hotelmanagement.model.Room;
import com.hotelmanagement.repository.interfaces.BookingRepository;
import com.hotelmanagement.repository.interfaces.RoomRepository;
import com.hotelmanagement.service.interfaces.BookingService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class BookingServiceImpl
        implements BookingService {

    @Autowired
    private BookingRepository bookingRepository;

    @Autowired
    private RoomRepository roomRepository;

    @Override
    public void createBooking(Booking booking) {

        bookingRepository.save(booking);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Booking> getAllBookings() {

        return bookingRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public List<Booking> getBookingsByUserId(Long userId) {

        return bookingRepository.findByUserId(userId);
    }

    @Override
    public void checkIn(Long bookingId) {

        Booking booking =
                bookingRepository.findById(bookingId);

        if (booking == null) {
            throw new RuntimeException("Booking not found");
        }

        booking.setBookingStatus("CHECKED_IN");

        Room room =
                booking.getRoom();

        room.setStatus("BOOKED");

        bookingRepository.update(booking);
        roomRepository.update(room);
    }

    @Override
    public void checkOut(Long bookingId) {

        Booking booking =
                bookingRepository.findById(bookingId);

        if (booking == null) {
            throw new RuntimeException("Booking not found");
        }

        booking.setBookingStatus("CHECKED_OUT");

        Room room =
                booking.getRoom();

        room.setStatus("AVAILABLE");

        bookingRepository.update(booking);
        roomRepository.update(room);
    }
}