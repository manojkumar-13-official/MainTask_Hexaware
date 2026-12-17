package org.example.dao;

import org.example.entity.Booking;

import java.util.List;
import java.util.Optional;

public interface BookingDao {
    void save(Booking booking);
    Optional<Booking> findById(String id);
    List<Booking> findAll();
}
