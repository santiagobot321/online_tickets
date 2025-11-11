package com.example.onlinetickets.service;

import com.example.onlinetickets.dto.VenueDTO;

import java.util.List;

public interface VenueService {

    VenueDTO create(VenueDTO venueDTO);
    List<VenueDTO> findAll();
    VenueDTO findById(Long id);
    VenueDTO update(Long id, VenueDTO venueDTO);
    void delete(Long id);

}
