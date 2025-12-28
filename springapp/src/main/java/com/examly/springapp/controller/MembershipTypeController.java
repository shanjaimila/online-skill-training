package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.model.MembershipType;
import com.examly.springapp.repository.MembershipTypeRepository;

@RestController
@RequestMapping("/api/membership-types")
public class MembershipTypeController {

  @Autowired
  private MembershipTypeRepository repo;

  @PostMapping
  public ResponseEntity<MembershipType> create(@RequestBody MembershipType type) {
    return new ResponseEntity<>(repo.save(type), HttpStatus.CREATED);
  }

  @PutMapping("/{id}")
  public ResponseEntity<MembershipType> update(
      @PathVariable Long id,
      @RequestBody MembershipType type) {

    MembershipType existing = repo.findById(id).orElse(null);
    existing.setTypeName(type.getTypeName());
    existing.setPrice(type.getPrice());
    existing.setDurationInMonths(type.getDurationInMonths());
    return ResponseEntity.ok(repo.save(existing));
  }

  @GetMapping
  public ResponseEntity<List<MembershipType>> getAll() {
    return ResponseEntity.ok(repo.findAll());
  }

  @GetMapping("/{id}")
  public ResponseEntity<MembershipType> getById(@PathVariable Long id) {
    return ResponseEntity.ok(repo.findById(id).orElse(null));
  }

  @GetMapping("/name/{name}")
public ResponseEntity<?> getByName(@PathVariable String name) {

  List<MembershipType> list = repo.findByTypeName(name);

  if (list.isEmpty()) {
    return ResponseEntity.status(204)
        .body("No membership types found");
  }

  return ResponseEntity.ok(list);
}


  @GetMapping("/price")
  public ResponseEntity<List<MembershipType>> getByPriceRange(
      @RequestParam double min,
      @RequestParam double max) {
    return ResponseEntity.ok(repo.findByPriceRange(min, max));
  }


  
  @GetMapping("/duration-greater/{duration}")
public ResponseEntity<?> getByDuration(@PathVariable int duration) {

  List<MembershipType> list = repo.findByDurationGreaterThan(duration);

  if (list.isEmpty()) {
    return ResponseEntity.status(204)
        .body("No membership types found with duration greater than " + duration);
  }

  return ResponseEntity.ok(list);
}

@GetMapping("/price-less/{price}")
public ResponseEntity<?> getByPriceLess(@PathVariable double price) {

  List<MembershipType> list = repo.findByPriceLessThan(price);

  if (list.isEmpty()) {
    return ResponseEntity.status(204)
        .body("No membership types found");
  }

  return ResponseEntity.ok(list);
}

}

