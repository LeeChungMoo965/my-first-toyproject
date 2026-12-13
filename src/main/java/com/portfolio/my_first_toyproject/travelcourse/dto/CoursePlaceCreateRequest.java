package com.portfolio.my_first_toyproject.travelcourse.dto;

import com.portfolio.my_first_toyproject.travelcourse.domain.PlaceCategory;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CoursePlaceCreateRequest {
    @NotBlank(message = "장소 이름은 필수입니다.")
    private String name;
    @NotNull(message = "장소 카테고리는 필수입니다.")
    private PlaceCategory category;
    @Min(value = 0, message = "가격은 0 이상이어야 합니다.")
    private int price;
    @Min(value = -90, message = "위도는 -90 이상이어야 합니다.")
    @Max(value = 90, message = "위도는 90 이하이어야 합니다.")
    private double latitude;
    @Min(value = -180, message = "경도는 -180 이상이어야 합니다.")
    @Max(value = 180, message = "경도는 180 이하이어야 합니다.")
    private double longitude;
    @NotBlank(message = "블로거 리뷰는 필수입니다.")
    private String bloggerReview;
}

