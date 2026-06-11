package com.hotelmanagement.service.impl;

import com.hotelmanagement.repository.interfaces.ReportRepository;
import com.hotelmanagement.service.interfaces.ReportService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class ReportServiceImpl implements ReportService {

    @Autowired
    private ReportRepository reportRepository;

    @Override
    public Long getTotalRooms() {
        return reportRepository.getTotalRooms();
    }

    @Override
    public Long getAvailableRooms() {
        return reportRepository.getAvailableRooms();
    }

    @Override
    public Long getBookedRooms() {
        return reportRepository.getBookedRooms();
    }

    @Override
    public Long getTotalCustomers() {
        return reportRepository.getTotalCustomers();
    }

    @Override
    public Long getTotalBookings() {
        return reportRepository.getTotalBookings();
    }

    @Override
    public BigDecimal getTotalPaidRevenue() {
        return reportRepository.getTotalPaidRevenue();
    }
}