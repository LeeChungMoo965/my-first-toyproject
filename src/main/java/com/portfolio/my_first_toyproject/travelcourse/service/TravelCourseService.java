package com.portfolio.my_first_toyproject.travelcourse.service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.portfolio.my_first_toyproject.travelcourse.domain.CoursePlace;
import com.portfolio.my_first_toyproject.travelcourse.domain.PlaceCategory;
import com.portfolio.my_first_toyproject.travelcourse.domain.TravelCourse;
import com.portfolio.my_first_toyproject.travelcourse.dto.CourseResultResponse;
import com.portfolio.my_first_toyproject.travelcourse.dto.TravelCourseCreateRequest;
import com.portfolio.my_first_toyproject.travelcourse.dto.TravelCourseResponse;
import com.portfolio.my_first_toyproject.travelcourse.dto.CoursePlaceCreateResponse;
import com.portfolio.my_first_toyproject.travelcourse.repository.CoursePlaceRepository;
import com.portfolio.my_first_toyproject.travelcourse.repository.TravelCourseRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class TravelCourseService {
    private final TravelCourseRepository travelCourseRepository;
    private final CoursePlaceRepository coursePlaceRepository;
    
    @Transactional
    public Long createTravelCourse(TravelCourseCreateRequest request,Long writerId) {
        TravelCourse travelCourse = TravelCourse.builder()
            .placeCategory(request.getPlaceCategory())
            .title(request.getTitle())
            .summary(request.getSummary())
            .publicContent(request.getPublicContent())
            .totalPrice(request.getTotalPrice())
            .writerId(writerId)
            .build();
        
        for (var coursePlaceRequest : request.getCoursePlaces()) {
            CoursePlace coursePlace = CoursePlace.builder()
                .travelCourse(travelCourse)
                .category(coursePlaceRequest.getCategory())
                .name(coursePlaceRequest.getName())
                .price(coursePlaceRequest.getPrice())
                .latitude(coursePlaceRequest.getLatitude())
                .longitude(coursePlaceRequest.getLongitude())
                .bloggerReview(coursePlaceRequest.getBloggerReview())
                .build();
            travelCourse.getPlaces().add(coursePlace);
        }
        TravelCourse savedTravelCourse = travelCourseRepository.save(travelCourse);
        return savedTravelCourse.getId();
    }
    @Transactional(readOnly = true)
    public List<TravelCourseResponse> getTravelCourse(String title, PlaceCategory category) {
        List<TravelCourse> travelCourses;
        
        if(title != null && category != null) {
            travelCourses = travelCourseRepository.findByTitleAndPlaceCategory(title, category);
        }
        else if(title != null) {
            travelCourses = travelCourseRepository.findByTitle(title);
        }
        else if(category != null) {
            travelCourses = travelCourseRepository.findByPlaceCategory(category);
        }
        else {
            travelCourses = travelCourseRepository.findAll();
        }
        return travelCourses.stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }
    private TravelCourseResponse toResponse(TravelCourse course) {
        List<CoursePlaceCreateResponse> placeResponses = course.getPlaces().stream()
                .map(place -> CoursePlaceCreateResponse.from(place))
                .collect(Collectors.toList());

        return TravelCourseResponse.builder()
                .id(course.getId())
                .title(course.getTitle())
                .summary(course.getSummary())
                .publicContent(course.getPublicContent())
                .placeCategory(course.getPlaceCategory())
                .totalPrice(course.getTotalPrice())
                .coursePlaces(placeResponses)
                .build();
    }
    @Transactional(readOnly = true)
    public TravelCourseResponse getTravelCourseById(Long id) {
        Optional<TravelCourse> travelCourseOptional = travelCourseRepository.findById(id);
        TravelCourse travelCourse = travelCourseOptional.orElseThrow(() -> new IllegalArgumentException("Travel course not found with id: " + id));

        return toResponse(travelCourse);
    }
    @Transactional
    public CourseResultResponse deleteTravelCourse(Long id, Long writerId) {
            TravelCourse travelCourse = travelCourseRepository.findById(id)
                    .orElseThrow(() -> new IllegalArgumentException("존재하지 않는 여행 코스입니다 id: " + id));
            if (!travelCourse.getWriterId().equals(writerId)) {
                throw new IllegalArgumentException("작성자만 코스를 삭제할 수 있습니다.");
            }
            travelCourseRepository.deleteById(id);
            return CourseResultResponse.success("삭제 성공", id);
        
    }
    @Transactional
    public CourseResultResponse updateTravelCourse(Long id, TravelCourseCreateRequest request, Long writerId) {
        TravelCourse travelCourse = travelCourseRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("존재하지 않는 여행 코스입니다 id: " + id));
        if (!travelCourse.getWriterId().equals(writerId)) {
            throw new IllegalArgumentException("작성자만 코스를 수정할 수 있습니다.");
        }
        travelCourse.updateFromRequest(request);
        travelCourseRepository.save(travelCourse);
        return CourseResultResponse.success("수정 성공", id);
    }
        @Transactional
        public CourseResultResponse patchTravelCourse(Long id, TravelCourseCreateRequest request, Long writerId) {
                TravelCourse travelCourse = travelCourseRepository.findById(id)
                        .orElseThrow(() -> new IllegalArgumentException("존재하지 않는 여행 코스입니다 id: " + id));
                if (!travelCourse.getWriterId().equals(writerId)) {
                    throw new IllegalArgumentException("작성자만 코스를 수정할 수 있습니다.");
                }
                travelCourse.patchFromRequest(request);
                travelCourseRepository.save(travelCourse);
                return CourseResultResponse.success("일부 수정 성공", id);
    }
}