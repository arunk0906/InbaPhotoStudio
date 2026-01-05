package com.example.iphotostudio.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.iphotostudio.Exception.EventBookException;
import com.example.iphotostudio.Model.EventBook;
import com.example.iphotostudio.Repository.EventBookRepository;

@Service
public class EventBookServiceImple implements EventBookService {
    @Autowired
    private EventBookRepository eventBookRepo;

    public String userEventBook(EventBook user) {
        try {
            if (user == null) {
                throw new EventBookException("Event booking data cannot be null");
            }

            eventBookRepo.save(user);
            return "Event booked successfully!";

        } catch (Exception e) {
            throw new EventBookException("Failed to book event: " + e.getMessage());
        }
    }

    @Override
    public List<EventBook> getAllEvents() {
        return eventBookRepo.findAll();
    }

    @Override
    public String deleteEventById(Long id) {
        try {
            if (id == null) {
                throw new EventBookException("ID cannot be null");
            }
            if (!eventBookRepo.existsById(id)) {
                throw new EventBookException("Event not found with id: " + id);
            }
            eventBookRepo.deleteById(id);
            return "Event deleted successfully";
        } catch (Exception e) {
            throw new EventBookException("Failed to delete event: " + e.getMessage());
        }
    }

}
