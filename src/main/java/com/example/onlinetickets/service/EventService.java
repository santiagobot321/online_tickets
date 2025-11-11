package com.example.onlinetickets.service;

import com.example.onlinetickets.dto.EventDTO;

import java.util.List;

public interface EventService {

    EventDTO create(EventDTO eventDTO);
    List<EventDTO> findAll();
    EventDTO findById(Long id);
    EventDTO update(Long id, EventDTO eventDTO);
    void delete(Long id);

}
