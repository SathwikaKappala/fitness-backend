package com.fitness.fitness_backend.controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.fitness.fitness_backend.model.UserData;
import com.fitness.fitness_backend.service.WorkoutService;
@RestController
@RequestMapping("/api")
@CrossOrigin
public class UserController {
    @Autowired
    private WorkoutService workoutService;
    @GetMapping("/test")
    public String test() {
        return "API Working";
    }
    @PostMapping("/recommend")
    public String recommendWorkout(@RequestBody UserData user) {
        return workoutService.getWorkout(user);
    }
}