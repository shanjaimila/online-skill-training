package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.model.Member;
import com.examly.springapp.service.MemberService;

@RestController
@RequestMapping("/api/members")
public class MemberController {

  @Autowired
  private MemberService service;

  @PostMapping
  public ResponseEntity<Member> create(@RequestBody Member member) {
    return new ResponseEntity<>(service.addMember(member), HttpStatus.CREATED);
  }

  @GetMapping("/{id}")
  public ResponseEntity<Member> getById(@PathVariable Long id) {
    return ResponseEntity.ok(service.getMemberById(id));
  }
  @GetMapping
  public ResponseEntity<List<Member>> getAll() {
    return ResponseEntity.ok(service.findAll());
  }

  @PutMapping("/{id}")
  public ResponseEntity<Member> update(
      @PathVariable Long id,
      @RequestBody Member member) {
    return ResponseEntity.ok(service.updateMember(id, member));
  }

  @GetMapping("/page/{page}/{size}")
  public ResponseEntity<List<Member>> pagination(
      @PathVariable int page,
      @PathVariable int size) {
    return ResponseEntity.ok(service.getMembers(page, size));
  }
}

