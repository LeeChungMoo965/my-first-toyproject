package com.portfolio.my_first_toyproject.travelcourse.dto;

import com.portfolio.my_first_toyproject.travelcourse.domain.CoursePlace;
import com.portfolio.my_first_toyproject.travelcourse.domain.PlaceCategory;
import com.portfolio.my_first_toyproject.travelcourse.domain.TravelCourse;

import lombok.Builder;


public class CoursePlaceCreateResponse {

    private PlaceCategory category;
    private String name;
    private int price;
    private double latitude;
    private double longitude;
    private String bloggerReview;

    @Builder
    public CoursePlaceCreateResponse(PlaceCategory category, String name, int price, double latitude, double longitude, String bloggerReview) {
        this.category = category;
        this.name = name;
        this.price = price;
        this.latitude = latitude;
        this.longitude = longitude;
        this.bloggerReview = bloggerReview; 
    }
    public static CoursePlaceCreateResponse from(CoursePlace courseplace ) {
        return CoursePlaceCreateResponse.builder()
                .category(courseplace.getCategory())
                .name(courseplace.getName())
                .price(courseplace.getPrice())
                .latitude(courseplace.getLatitude())
                .longitude(courseplace.getLongitude())
                .bloggerReview(courseplace.getBloggerReview())
                .build();
    }
}