package com.petpuja.service;

import com.petpuja.model.Recommendation;
import com.petpuja.repository
        .RecommendationRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RecommendationService {

    @Autowired
    private RecommendationRepository
            recommendationRepository;

    // =========================
    // ADD RECOMMENDATION
    // =========================
    public Recommendation addRecommendation(
            Recommendation recommendation) {

        return recommendationRepository
                .save(recommendation);
    }

    // =========================
    // GET ALL RECOMMENDATIONS
    // =========================
    public List<Recommendation>
    getAllRecommendations() {

        return recommendationRepository
                .findAll();
    }

    // =========================
    // GET BY CATEGORY
    // =========================
    public List<Recommendation>
    getByCategory(String category) {

        return recommendationRepository
                .findByCategory(category);
    }

    // =========================
    // HIGHLY RATED FOODS
    // =========================
    public List<Recommendation>
    getHighlyRatedFoods() {

        return recommendationRepository
                .findByHighlyRated(true);
    }

    // =========================
    // TOP SELLING FOODS
    // =========================
    public List<Recommendation>
    getTopSellingFoods() {

        return recommendationRepository
                .findByTopSelling(true);
    }

    // =========================
    // WEEKEND SPECIAL FOODS
    // =========================
    public List<Recommendation>
    getWeekendSpecialFoods() {

        return recommendationRepository
                .findByWeekendSpecial(true);
    }

    // =========================
    // FESTIVAL SPECIAL FOODS
    // =========================
    public List<Recommendation>
    getFestivalSpecialFoods() {

        return recommendationRepository
                .findByFestivalSpecial(true);
    }

    // =========================
    // VEG / NON VEG FILTER
    // =========================
    public List<Recommendation>
    getByFoodType(
            String foodType) {

        return recommendationRepository
                .findByFoodType(foodType);
    }

    // =========================
    // SPICY LEVEL FILTER
    // =========================
    public List<Recommendation>
    getBySpicyLevel(
            String spicyLevel) {

        return recommendationRepository
                .findBySpicyLevel(spicyLevel);
    }

    // =========================
    // TRENDING TODAY
    // =========================
    public List<Recommendation>
    getTrendingFoods() {

        return recommendationRepository
                .findByTrendingToday(true);
    }

    // =========================
    // HAPPY HOUR FOODS
    // =========================
    public List<Recommendation>
    getHappyHourFoods() {

        return recommendationRepository
                .findByHappyHour(true);
    }

    // =========================
    // AI RECOMMENDED FOODS
    // =========================
    public List<Recommendation>
    getAIRecommendedFoods() {

        return recommendationRepository
                .findByAiRecommended(true);
    }

    // =========================
    // COMBO AVAILABLE FOODS
    // =========================
    public List<Recommendation>
    getComboFoods() {

        return recommendationRepository
                .findByComboAvailable(true);
    }
}