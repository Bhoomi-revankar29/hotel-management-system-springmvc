package com.hotelmanagement.springcontroller;

import com.hotelmanagement.model.Room;
import com.hotelmanagement.service.interfaces.ReportService;
import com.hotelmanagement.service.interfaces.RoomService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.math.BigDecimal;

@Controller
public class AdminSpringController {

    @Autowired
    private RoomService roomService;

    @Autowired
    private ReportService reportService;

    @GetMapping("/admin/dashboard")
    public String adminDashboard() {
        return "admin/admin-dashboard";
    }

    @GetMapping("/admin/rooms")
    public String viewRooms(Model model) {

        model.addAttribute(
                "rooms",
                roomService.getAllRooms());

        return "admin/room-list";
    }

    @GetMapping("/admin/room/add")
    public String showAddRoomForm() {
        return "admin/add-room";
    }

    @PostMapping("/admin/room/add")
    public String addRoom(
            @RequestParam("roomNumber") String roomNumber,
            @RequestParam("roomType") String roomType,
            @RequestParam("price") String price,
            @RequestParam("capacity") String capacity,
            @RequestParam("status") String status) {

        Room room = new Room();

        room.setRoomNumber(roomNumber);
        room.setRoomType(roomType);
        room.setPricePerDay(new BigDecimal(price));
        room.setCapacity(Integer.parseInt(capacity));
        room.setStatus(status);

        roomService.createRoom(room);

        return "redirect:/spring/admin/rooms";
    }

    @GetMapping("/admin/room/delete")
    public String deleteRoom(
            @RequestParam("id") Long id) {

        roomService.deleteRoom(id);

        return "redirect:/spring/admin/rooms";
    }

    @GetMapping("/admin/room/edit")
    public String showEditRoomForm(
            @RequestParam("id") Long id,
            Model model) {

        Room room =
                roomService.getRoom(id);

        model.addAttribute(
                "room",
                room);

        return "admin/edit-room";
    }

    @PostMapping("/admin/room/edit")
    public String updateRoom(
            @RequestParam("roomId") Long roomId,
            @RequestParam("roomNumber") String roomNumber,
            @RequestParam("roomType") String roomType,
            @RequestParam("price") String price,
            @RequestParam("capacity") String capacity,
            @RequestParam("status") String status) {

        Room room = new Room();

        room.setRoomId(roomId);
        room.setRoomNumber(roomNumber);
        room.setRoomType(roomType);
        room.setPricePerDay(new BigDecimal(price));
        room.setCapacity(Integer.parseInt(capacity));
        room.setStatus(status);

        roomService.updateRoom(room);

        return "redirect:/spring/admin/rooms";
    }

    @GetMapping("/admin/reports")
    public String reports(Model model) {

        model.addAttribute(
                "totalRooms",
                reportService.getTotalRooms());

        model.addAttribute(
                "availableRooms",
                reportService.getAvailableRooms());

        model.addAttribute(
                "bookedRooms",
                reportService.getBookedRooms());

        model.addAttribute(
                "totalCustomers",
                reportService.getTotalCustomers());

        model.addAttribute(
                "totalBookings",
                reportService.getTotalBookings());

        model.addAttribute(
                "totalPaidRevenue",
                reportService.getTotalPaidRevenue());

        return "admin/admin-reports";
    }
}