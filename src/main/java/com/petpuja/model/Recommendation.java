package com.petpuja.model;

import jakarta.persistence.*;

@Entity
@Table(name = "recommendations")
public class Recommendation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long recommendationId;

    // FOOD NAME
    private String recommendedItem;

    // CATEGORY
    private String category;

    // FOOD RATING
    private Double rating;

    // WEEKEND SPECIAL
    private Boolean weekendSpecial;

    // FESTIVAL SPECIAL
    private Boolean festivalSpecial;

    // TOP SELLING FOOD
    private Boolean topSelling;

    // HIGHLY RATED FOOD
    private Boolean highlyRated;

    // SPICY LEVEL
    // LOW / MEDIUM / HIGH / EXTRA_SPICY
    private String spicyLevel;

    // VEG / NON VEG / EGG
    private String foodType;

    // COMBO AVAILABLE
    private Boolean comboAvailable;

    // COMBO ITEMS
    private String comboItems;

    // COMBO PRICE
    private Double comboPrice;

    // TRENDING TODAY
    private Boolean trendingToday;

    // HAPPY HOUR
    private Boolean happyHour;

    // OFFER PRICE
    private Double offerPrice;

    // AVAILABLE TIME
    // Example: 6PM-10PM
    private String availableTime;

    // AI RECOMMENDED
    private Boolean aiRecommended;

    // =========================
    // GETTERS AND SETTERS
    // =========================

    public Long getRecommendationId() {
        return recommendationId;
    }

    public void setRecommendationId(
            Long recommendationId) {

        this.recommendationId =
                recommendationId;
    }

    public String getRecommendedItem() {
        return recommendedItem;
    }

    public void setRecommendedItem(
            String recommendedItem) {

        this.recommendedItem =
                recommendedItem;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(
            String category) {

        this.category = category;
    }

    public Double getRating() {
        return rating;
    }

    public void setRating(
            Double rating) {

        this.rating = rating;
    }

    public Boolean getWeekendSpecial() {
        return weekendSpecial;
    }

    public void setWeekendSpecial(
            Boolean weekendSpecial) {

        this.weekendSpecial =
                weekendSpecial;
    }

    public Boolean getFestivalSpecial() {
        return festivalSpecial;
    }

    public void setFestivalSpecial(
            Boolean festivalSpecial) {

        this.festivalSpecial =
                festivalSpecial;
    }

    public Boolean getTopSelling() {
        return topSelling;
    }

    public void setTopSelling(
            Boolean topSelling) {

        this.topSelling = topSelling;
    }

    public Boolean getHighlyRated() {
        return highlyRated;
    }

    public void setHighlyRated(
            Boolean highlyRated) {

        this.highlyRated =
                highlyRated;
    }

    public String getSpicyLevel() {
        return spicyLevel;
    }

    public void setSpicyLevel(
            String spicyLevel) {

        this.spicyLevel =
                spicyLevel;
    }

    public String getFoodType() {
        return foodType;
    }

    public void setFoodType(
            String foodType) {

        this.foodType = foodType;
    }

    public Boolean getComboAvailable() {
        return comboAvailable;
    }

    public void setComboAvailable(
            Boolean comboAvailable) {

        this.comboAvailable =
                comboAvailable;
    }

    public String getComboItems() {
        return comboItems;
    }

    public void setComboItems(
            String comboItems) {

        this.comboItems =
                comboItems;
    }

    public Double getComboPrice() {
        return comboPrice;
    }

    public void setComboPrice(
            Double comboPrice) {

        this.comboPrice =
                comboPrice;
    }

    public Boolean getTrendingToday() {
        return trendingToday;
    }

    public void setTrendingToday(
            Boolean trendingToday) {

        this.trendingToday =
                trendingToday;
    }

    public Boolean getHappyHour() {
        return happyHour;
    }

    public void setHappyHour(
            Boolean happyHour) {

        this.happyHour =
                happyHour;
    }

    public Double getOfferPrice() {
        return offerPrice;
    }

    public void setOfferPrice(
            Double offerPrice) {

        this.offerPrice =
                offerPrice;
    }

    public String getAvailableTime() {
        return availableTime;
    }

    public void setAvailableTime(
            String availableTime) {

        this.availableTime =
                availableTime;
    }

    public Boolean getAiRecommended() {
        return aiRecommended;
    }

    public void setAiRecommended(
            Boolean aiRecommended) {

        this.aiRecommended =
                aiRecommended;
    }
}