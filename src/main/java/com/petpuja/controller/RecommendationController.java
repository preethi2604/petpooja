package com.petpuja.controller;

import com.petpuja.model.Recommendation;
import com.petpuja.service.RecommendationService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/recommendations")
public class RecommendationController {

    @Autowired
    private RecommendationService
            recommendationService;

    // =========================
    // ADD RECOMMENDATION
    // =========================
    @PostMapping
    public Recommendation addRecommendation(
            @RequestBody
            Recommendation recommendation) {

        return recommendationService
                .addRecommendation(
                        recommendation);
    }

    // =========================
    // GET ALL RECOMMENDATIONS
    // =========================
    @GetMapping
    public List<Recommendation>
    getAllRecommendations() {

        return recommendationService
                .getAllRecommendations();
    }

    // =========================
    // GET CATEGORY BASED FOODS
    // =========================
    @GetMapping("/category/{category}")
    public List<Recommendation>
    getByCategory(
            @PathVariable
            String category) {

        return recommendationService
                .getByCategory(category);
    }

    // =========================
    // GET HIGHLY RATED FOODS
    // =========================
    @GetMapping("/highly-rated")
    public List<Recommendation>
    getHighlyRatedFoods() {

        return recommendationService
                .getHighlyRatedFoods();
    }

    // =========================
    // GET TOP SELLING FOODS
    // =========================
    @GetMapping("/top-selling")
    public List<Recommendation>
    getTopSellingFoods() {

        return recommendationService
                .getTopSellingFoods();
    }

    // =========================
    // GET WEEKEND SPECIAL FOODS
    // =========================
    @GetMapping("/weekend-special")
    public List<Recommendation>
    getWeekendSpecialFoods() {

        return recommendationService
                .getWeekendSpecialFoods();
    }

    // =========================
    // GET FESTIVAL SPECIAL FOODS
    // =========================
    @GetMapping("/festival-special")
    public List<Recommendation>
    getFestivalSpecialFoods() {

        return recommendationService
                .getFestivalSpecialFoods();
    }

    // =========================
    // GET VEG / NON VEG FOODS
    // =========================
    @GetMapping("/food-type/{foodType}")
    public List<Recommendation>
    getByFoodType(
            @PathVariable
            String foodType) {

        return recommendationService
                .getByFoodType(foodType);
    }

    // =========================
    // GET SPICY LEVEL FOODS
    // =========================
    @GetMapping("/spicy/{level}")
    public List<Recommendation>
    getBySpicyLevel(
            @PathVariable
            String level) {

        return recommendationService
                .getBySpicyLevel(level);
    }

    // =========================
    // GET TRENDING FOODS
    // =========================
    @GetMapping("/trending")
    public List<Recommendation>
    getTrendingFoods() {

        return recommendationService
                .getTrendingFoods();
    }

    // =========================
    // GET HAPPY HOUR FOODS
    // =========================
    @GetMapping("/happy-hour")
    public List<Recommendation>
    getHappyHourFoods() {

        return recommendationService
                .getHappyHourFoods();
    }

    // =========================
    // GET AI RECOMMENDED FOODS
    // =========================
    @GetMapping("/ai-recommended")
    public List<Recommendation>
    getAIRecommendedFoods() {

        return recommendationService
                .getAIRecommendedFoods();
    }

    // =========================
    // GET COMBO FOODS
    // =========================
    @GetMapping("/combo")
    public List<Recommendation>
    getComboFoods() {

        return recommendationService
                .getComboFoods();
    }
}