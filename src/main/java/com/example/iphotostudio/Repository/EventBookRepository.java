package com.example.iphotostudio.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.iphotostudio.Model.EventBook;

@Repository
public interface EventBookRepository extends JpaRepository<EventBook, Long> {

}
