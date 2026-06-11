package com.hotelmanagement.repository.impl;

import com.hotelmanagement.model.Payment;
import com.hotelmanagement.repository.interfaces.PaymentRepository;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class PaymentRepositoryImpl
        implements PaymentRepository {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public void save(Payment payment) {
        entityManager.persist(payment);
    }

    @Override
    public List<Payment> findAll() {
        return entityManager.createQuery(
                "FROM Payment",
                Payment.class
        ).getResultList();
    }

    @Override
    public Payment findById(Long paymentId) {
        return entityManager.find(
                Payment.class,
                paymentId);
    }

    @Override
    public Payment findByBookingId(Long bookingId) {

        return entityManager.createQuery(
                        "SELECT p FROM Payment p WHERE p.booking.bookingId = :bookingId",
                        Payment.class)
                .setParameter("bookingId", bookingId)
                .getResultStream()
                .findFirst()
                .orElse(null);
    }

    @Override
    public void update(Payment payment) {
        entityManager.merge(payment);
    }
}