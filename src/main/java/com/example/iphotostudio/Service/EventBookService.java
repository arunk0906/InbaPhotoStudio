package com.example.iphotostudio.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.iphotostudio.Model.EventBook;

@Service
public interface EventBookService {

    public String userEventBook(EventBook user);

    public List<EventBook> getAllEvents();

    public String deleteEventById(Long id);

}
