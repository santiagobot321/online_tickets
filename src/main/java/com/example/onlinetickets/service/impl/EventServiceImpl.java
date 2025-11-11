package com.example.onlinetickets.service.impl;

import com.example.onlinetickets.repository.EventRepository;
import com.example.onlinetickets.service.EventService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class EventServiceImpl implements EventService {

    @Autowired
    private EventRepository eventRepository;

}
