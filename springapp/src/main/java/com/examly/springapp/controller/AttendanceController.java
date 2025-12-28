package com.examly.springapp.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.Attendance;

@RestController
@RequestMapping("/api/attendance")
public class AttendanceController
{
  @GetMapping("/Attendance")
  public String GetAttendance(@PathVariable Attendance attendance)
  {
    return "Attendance";
  }
  
}

