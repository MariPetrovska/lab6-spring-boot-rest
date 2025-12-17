package com.example.demo.controller;

import com.example.demo.model.Flight;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/flights")
public class FlightController {

    // "Емуляція БД"
    private static final List<Flight> flights = new ArrayList<>();

    // Заповнюємо список тестовими даними один раз
    static {
        flights.add(new Flight(
                1,
                "Kyiv",
                "Lviv",
                LocalDateTime.now().plusDays(1),
                LocalDateTime.now().plusDays(1).plusHours(1),
                2500.0,
                "PS-101",
                LocalDateTime.now()
        ));

        flights.add(new Flight(
                2,
                "Odesa",
                "Warsaw",
                LocalDateTime.now().plusDays(2),
                LocalDateTime.now().plusDays(2).plusHours(2),
                5200.0,
                "PS-202",
                LocalDateTime.now()
        ));
    }

    // 1) GET /flights -> 200
    @GetMapping
    public List<Flight> getAllFlights() {
        return flights;
    }

    // 2) GET /flights/{id} -> 200 (якщо немає, повернемо 404, це логічно)
    @GetMapping("/{id}")
    public Flight getFlightById(@PathVariable long id) {
        return flights.stream()
                .filter(f -> f.getId() == id)
                .findFirst()
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Flight not found"));
    }

    // 3) POST /flights -> 201
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Flight createFlight(@RequestBody Flight flight) {
        // Якщо id не заданий або 0 — згенеруємо
        if (flight.getId() <= 0) {
            long nextId = flights.stream().mapToLong(Flight::getId).max().orElse(0) + 1;
            flight.setId(nextId);
        } else {
            // Якщо id вже існує — 409
            boolean exists = flights.stream().anyMatch(f -> f.getId() == flight.getId());
            if (exists) {
                throw new ResponseStatusException(HttpStatus.CONFLICT, "Flight with this id already exists");
            }
        }

        // Якщо creation_date не заданий — поставимо поточний час
        if (flight.getCreation_date() == null) {
            flight.setCreation_date(LocalDateTime.now());
        }

        flights.add(flight);
        return flight;
    }

    // 4) DELETE /flights/{id} -> 204
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteFlight(@PathVariable long id) {
        boolean removed = flights.removeIf(f -> f.getId() == id);
        if (!removed) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Flight not found");
        }
    }
}