package com.portfolio.my_first_toyproject.travelcourse.domain;

import java.util.ArrayList;
import java.util.List;

import com.portfolio.my_first_toyproject.travelcourse.dto.TravelCourseCreateRequest;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Getter
@NoArgsConstructor
public class TravelCourse {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private PlaceCategory placeCategory;
    @Column(nullable = false)
    private String title; // 제목

    @Column(nullable = false)
    private String summary; // 요약
  
    @Column(nullable = false)
    private String publicContent; // 공개 콘텐츠
    @Column(nullable = false)
    private Long writerId;
    @Column(nullable = false)
    private int totalPrice ; // 총 가격
    
    // 양방향 매핑 (코스 안에 여러 장소들이 포함됨)
    @OneToMany(mappedBy = "travelCourse", cascade = CascadeType.ALL)
    private List<CoursePlace> places = new ArrayList<>();
    
    @Builder 
    public TravelCourse(PlaceCategory placeCategory, Long writerId, String title, String summary, String publicContent, int totalPrice) {
        this.placeCategory = placeCategory;
        this.writerId = writerId;
        this.title = title;
        this.summary = summary;
        this.publicContent = publicContent;
        this.totalPrice = totalPrice;
    }
    public void updateFromRequest(TravelCourseCreateRequest request) {
    if (request.getTitle() != null && !request.getTitle().isBlank()) {
        this.title = request.getTitle();
    }
    if (request.getSummary() != null && !request.getSummary().isBlank()) {
        this.summary = request.getSummary();
    }
    if (request.getPublicContent() != null && !request.getPublicContent().isBlank()) {
        this.publicContent = request.getPublicContent();
    }
    if (request.getPlaceCategory() != null) {
        this.placeCategory = request.getPlaceCategory();
    }
    this.totalPrice = request.getTotalPrice();
}
    public void patchFromRequest(TravelCourseCreateRequest request) {
        if (request.getTitle() != null && !request.getTitle().isBlank()) {
            this.title = request.getTitle();
        }
        if (request.getSummary() != null && !request.getSummary().isBlank()) {
            this.summary = request.getSummary();
        }
        if (request.getPublicContent() != null && !request.getPublicContent().isBlank()) {
            this.publicContent = request.getPublicContent();
        }
        if (request.getPlaceCategory() != null) {
            this.placeCategory = request.getPlaceCategory();
        }
        if (request.getTotalPrice() >= 0) {
            this.totalPrice = request.getTotalPrice();
        }
    }
}