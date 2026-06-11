package com.hotelmanagement.repository.impl;

import com.hotelmanagement.model.Booking;
import com.hotelmanagement.repository.interfaces.BookingRepository;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class BookingRepositoryImpl
        implements BookingRepository {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public void save(Booking booking) {

        entityManager.persist(booking);
    }

    @Override
    public List<Booking> findAll() {

        return entityManager.createQuery(
                "FROM Booking",
                Booking.class
        ).getResultList();
    }

    @Override
    public List<Booking> findByUserId(Long userId) {

        return entityManager.createQuery(
                        "SELECT b FROM Booking b WHERE b.user.userId = :userId",
                        Booking.class)
                .setParameter("userId", userId)
                .getResultList();
    }

    @Override
    public Booking findById(Long bookingId) {

        return entityManager.find(
                Booking.class,
                bookingId);
    }

    @Override
    public void update(Booking booking) {

        entityManager.merge(booking);
    }
}