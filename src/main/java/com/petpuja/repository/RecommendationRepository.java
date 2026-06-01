package com.petpuja.repository;

import com.petpuja.model.Recommendation;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RecommendationRepository
        extends JpaRepository<Recommendation, Long> {

    // =========================
    // CATEGORY BASED FOODS
    // =========================
    List<Recommendation>
    findByCategory(String category);

    // =========================
    // HIGHLY RATED FOODS
    // =========================
    List<Recommendation>
    findByHighlyRated(
            Boolean highlyRated);

    // =========================
    // TOP SELLING FOODS
    // =========================
    List<Recommendation>
    findByTopSelling(
            Boolean topSelling);

    // =========================
    // WEEKEND SPECIAL FOODS
    // =========================
    List<Recommendation>
    findByWeekendSpecial(
            Boolean weekendSpecial);

    // =========================
    // FESTIVAL SPECIAL FOODS
    // =========================
    List<Recommendation>
    findByFestivalSpecial(
            Boolean festivalSpecial);

    // =========================
    // VEG / NON VEG FILTER
    // =========================
    List<Recommendation>
    findByFoodType(String foodType);

    // =========================
    // SPICY LEVEL FILTER
    // =========================
    List<Recommendation>
    findBySpicyLevel(
            String spicyLevel);

    // =========================
    // TRENDING TODAY
    // =========================
    List<Recommendation>
    findByTrendingToday(
            Boolean trendingToday);

    // =========================
    // HAPPY HOUR FOODS
    // =========================
    List<Recommendation>
    findByHappyHour(
            Boolean happyHour);

    // =========================
    // AI RECOMMENDED FOODS
    // =========================
    List<Recommendation>
    findByAiRecommended(
            Boolean aiRecommended);

    // =========================
    // COMBO AVAILABLE FOODS
    // =========================
    List<Recommendation>
    findByComboAvailable(
            Boolean comboAvailable);
}