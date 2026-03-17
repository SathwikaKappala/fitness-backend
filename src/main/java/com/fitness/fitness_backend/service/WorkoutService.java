package com.fitness.fitness_backend.service;

import org.springframework.stereotype.Service;
import com.fitness.fitness_backend.model.UserData;

@Service
public class WorkoutService {

    public String getWorkout(UserData user) {

        if(user.getWeight() > 80) {
            return "Recommended Workout: Cardio, Running, Cycling";
        }

        if(user.getWeight() < 60) {
            return "Recommended Workout: Strength Training, Pushups, Squats";
        }

        return "Recommended Workout: Yoga, Plank, Stretching";
    }
}