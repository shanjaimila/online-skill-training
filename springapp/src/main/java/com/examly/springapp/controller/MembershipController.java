package com.examly.springapp.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.Membership;
@RestController
@RequestMapping("/api")
public class MembershipController
{
  @GetMapping("/membership")
  public String getMembership(@PathVariable Membership membership)
  {
    return "Membership";
  }
}
