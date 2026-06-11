package com.hotelmanagement.service.impl;

import com.hotelmanagement.model.Room;
import com.hotelmanagement.repository.interfaces.RoomRepository;
import com.hotelmanagement.service.interfaces.RoomService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class RoomServiceImpl
        implements RoomService {

    @Autowired
    private RoomRepository roomRepository;

    @Override
    public void createRoom(Room room) {

        roomRepository.save(room);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Room> getAllRooms() {

        return roomRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Room getRoom(Long id) {

        return roomRepository.findById(id);
    }

    @Override
    public void updateRoom(Room room) {

        roomRepository.update(room);
    }

    @Override
    public void deleteRoom(Long id) {

        Room room =
                roomRepository.findById(id);

        if (room == null) {
            throw new RuntimeException("Room not found");
        }

        if ("BOOKED".equalsIgnoreCase(room.getStatus())
                || "OCCUPIED".equalsIgnoreCase(room.getStatus())) {

            throw new RuntimeException(
                    "Booked or occupied room cannot be deleted");
        }

        roomRepository.delete(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Room> getAvailableRooms() {

        return roomRepository.findAvailableRooms();
    }
}