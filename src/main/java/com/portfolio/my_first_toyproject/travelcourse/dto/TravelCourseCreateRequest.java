package com.portfolio.my_first_toyproject.travelcourse.dto;

import java.util.List;

import com.portfolio.my_first_toyproject.travelcourse.domain.PlaceCategory;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor // JSON 데이터를 DTO로 변환할 때 필수!
@AllArgsConstructor
@Builder // 이따가 테스트 코드 짤 때 객체를 편하게 만들기 위해 추가
public class TravelCourseCreateRequest {
    
    private Long writerId;
    @NotBlank(message = "제목은 필수입니다.")
    private String title;
    private String summary;
    @NotBlank(message = "공개 콘텐츠는 필수입니다.")
    private String publicContent;
    @NotNull(message = "장소 카테고리는 필수입니다.")  
    private PlaceCategory placeCategory;
    @Min(value = 0, message = "총 가격은 0 이상이어야 합니다.")
    private int totalPrice;
    @NotEmpty(message = "코스 장소는 필수입니다.")
    private List<CoursePlaceCreateRequest> coursePlaces;
    
    // premiumContent는 엔티티에 없으므로 삭제했습니다!
}