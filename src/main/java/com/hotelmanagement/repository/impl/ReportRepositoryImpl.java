package com.hotelmanagement.repository.impl;

import com.hotelmanagement.config.JPAUtil;
import com.hotelmanagement.repository.interfaces.ReportRepository;

import jakarta.persistence.EntityManager;

import org.springframework.stereotype.Repository;

import java.math.BigDecimal;

@Repository
public class ReportRepositoryImpl implements ReportRepository {

    @Override
    public Long getTotalRooms() {

        EntityManager em =
                JPAUtil.getEntityManagerFactory().createEntityManager();

        try {
            return em.createQuery(
                    "SELECT COUNT(r) FROM Room r",
                    Long.class
            ).getSingleResult();

        } finally {
            em.close();
        }
    }

    @Override
    public Long getAvailableRooms() {

        EntityManager em =
                JPAUtil.getEntityManagerFactory().createEntityManager();

        try {
            return em.createQuery(
                            "SELECT COUNT(r) FROM Room r WHERE r.status = :status",
                            Long.class)
                    .setParameter("status", "AVAILABLE")
                    .getSingleResult();

        } finally {
            em.close();
        }
    }

    @Override
    public Long getBookedRooms() {

        EntityManager em =
                JPAUtil.getEntityManagerFactory().createEntityManager();

        try {
            return em.createQuery(
                            "SELECT COUNT(r) FROM Room r WHERE r.status = :status",
                            Long.class)
                    .setParameter("status", "BOOKED")
                    .getSingleResult();

        } finally {
            em.close();
        }
    }

    @Override
    public Long getTotalCustomers() {

        EntityManager em =
                JPAUtil.getEntityManagerFactory().createEntityManager();

        try {
            return em.createQuery(
                            "SELECT COUNT(u) FROM User u WHERE u.role.roleName = :role",
                            Long.class)
                    .setParameter("role", "CUSTOMER")
                    .getSingleResult();

        } finally {
            em.close();
        }
    }

    @Override
    public Long getTotalBookings() {

        EntityManager em =
                JPAUtil.getEntityManagerFactory().createEntityManager();

        try {
            return em.createQuery(
                    "SELECT COUNT(b) FROM Booking b",
                    Long.class
            ).getSingleResult();

        } finally {
            em.close();
        }
    }

    @Override
    public BigDecimal getTotalPaidRevenue() {

        EntityManager em =
                JPAUtil.getEntityManagerFactory().createEntityManager();

        try {
            return em.createQuery(
                            "SELECT COALESCE(SUM(p.amount), 0) FROM Payment p WHERE p.paymentStatus = :status",
                            BigDecimal.class)
                    .setParameter("status", "PAID")
                    .getSingleResult();

        } finally {
            em.close();
        }
    }
}