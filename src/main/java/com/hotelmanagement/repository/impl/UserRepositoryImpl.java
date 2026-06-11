package com.hotelmanagement.repository.impl;

import com.hotelmanagement.model.User;
import com.hotelmanagement.repository.interfaces.UserRepository;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;

import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class UserRepositoryImpl
        implements UserRepository {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public void save(User user) {

        entityManager.persist(user);
    }

    @Override
    public User findByEmail(String email) {

        TypedQuery<User> query =
                entityManager.createQuery(
                        "SELECT u FROM User u WHERE u.email = :email",
                        User.class);

        query.setParameter(
                "email",
                email);

        return query.getResultStream()
                .findFirst()
                .orElse(null);
    }

    @Override
    public List<User> findAll() {

        return entityManager.createQuery(
                        "FROM User",
                        User.class)
                .getResultList();
    }
}