package com.example.iphotostudio.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.yaml.snakeyaml.events.Event;

import com.example.iphotostudio.Model.EventBook;
import com.example.iphotostudio.Service.EventBookService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
@RequestMapping("/eventbook")
@CrossOrigin(origins = "http://localhost:5173")
public class EventBookController {

   @Autowired
   private EventBookService eventbookservice;

   @PostMapping("/save")
   public ResponseEntity<String> saveEvent(@RequestBody EventBook eventBook) {
      String response = eventbookservice.userEventBook(eventBook);
      return ResponseEntity.ok(response);
   }

   @GetMapping("/allevents")
   public ResponseEntity<List<EventBook>> getAllEvents() {
      List<EventBook> events = eventbookservice.getAllEvents();
      return ResponseEntity.ok(events);
   }

   @DeleteMapping("/{id}")
   public ResponseEntity<String> deleteEvent(@PathVariable Long id) {
      String response = eventbookservice.deleteEventById(id);
      return ResponseEntity.ok(response);
   }

}
