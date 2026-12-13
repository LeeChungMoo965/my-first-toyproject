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
        
        
        if(title != null && category != null) {
            List<TravelCourse> travelCoursesByTitleAndCategory = travelCourseRepository.findByTitleAndPlaceCategory(title, category);
            return travelCoursesByTitleAndCategory.stream()
                    .map(course -> TravelCourseResponse.builder()
                            .id(course.getId())
                            .title(course.getTitle())
                            .summary(course.getSummary())
                        .publicContent(course.getPublicContent())
                        .placeCategory(course.getPlaceCategory())
                        .totalPrice(course.getTotalPrice())
                        .build())
                .collect(Collectors.toList());
        }
        else if(title != null) {
            List<TravelCourse> travelCoursesByTitle = travelCourseRepository.findByTitle(title);
            return travelCoursesByTitle.stream()
                    .map(course -> TravelCourseResponse.builder()
                            .id(course.getId())
                            .title(course.getTitle())
                            .summary(course.getSummary())
                        .publicContent(course.getPublicContent())
                        .placeCategory(course.getPlaceCategory())
                        .totalPrice(course.getTotalPrice())
                        .build())
                .collect(Collectors.toList());
        }
        else if(category != null) {
            List<TravelCourse> travelCoursesByCategory = travelCourseRepository.findByPlaceCategory(category);
            return travelCoursesByCategory.stream()
                    .map(course -> TravelCourseResponse.builder()
                            .id(course.getId())
                            .title(course.getTitle())
                            .summary(course.getSummary())
                        .publicContent(course.getPublicContent())
                        .placeCategory(course.getPlaceCategory())
                        .totalPrice(course.getTotalPrice())
                        .build())
                .collect(Collectors.toList());
        }
        else {
            List<TravelCourse> allCourses = travelCourseRepository.findAll();
            return allCourses.stream()
                    .map(course -> TravelCourseResponse.builder()
                            .id(course.getId())
                            .title(course.getTitle())
                            .summary(course.getSummary())
                        .publicContent(course.getPublicContent())
                        .placeCategory(course.getPlaceCategory())
                        .totalPrice(course.getTotalPrice())
                        .build())
                .collect(Collectors.toList());
        }
    }
    @Transactional(readOnly = true)
    public TravelCourseResponse getTravelCourseById(Long id) {
        Optional<TravelCourse> travelCourseOptional = travelCourseRepository.findById(id);
        TravelCourse travelCourse = travelCourseOptional.orElseThrow(() -> new IllegalArgumentException("Travel course not found with id: " + id));

        return TravelCourseResponse.builder()
                .id(travelCourse.getId())
                .title(travelCourse.getTitle())
                .summary(travelCourse.getSummary())
                .publicContent(travelCourse.getPublicContent())
                .placeCategory(travelCourse.getPlaceCategory())
                .totalPrice(travelCourse.getTotalPrice())
                .build();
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