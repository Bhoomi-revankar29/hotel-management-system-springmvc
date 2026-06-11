package com.hotelmanagement.repository.impl;

import com.hotelmanagement.model.Room;
import com.hotelmanagement.repository.interfaces.RoomRepository;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class RoomRepositoryImpl
        implements RoomRepository {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public void save(Room room) {

        entityManager.persist(room);
    }

    @Override
    public List<Room> findAll() {

        return entityManager.createQuery(
                        "FROM Room",
                        Room.class)
                .getResultList();
    }

    @Override
    public Room findById(Long id) {

        return entityManager.find(
                Room.class,
                id);
    }

    @Override
    public void update(Room room) {

        entityManager.merge(room);
    }

    @Override
    public void delete(Long id) {

        Room room =
                entityManager.find(
                        Room.class,
                        id);

        if (room != null) {

            room.setStatus("INACTIVE");

            entityManager.merge(room);
        }
    }

    @Override
    public List<Room> findAvailableRooms() {

        return entityManager.createQuery(
                        "FROM Room r WHERE r.status = :status",
                        Room.class)
                .setParameter(
                        "status",
                        "AVAILABLE")
                .getResultList();
    }
}