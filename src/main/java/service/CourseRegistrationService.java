package service;

import domain.Course;
import domain.CourseRegistration;
import dto.CourseSummaryDTO;
import dto.Response;
import dto.CourseRegistrationDTO;
import mapper.CourseRegistrationMapper;
import repository.CourseRepository;
import repository.CourseRegistrationRepository;

import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;


public class CourseRegistrationService {

    private final CourseRegistrationRepository courseRegistrationRepository;
    private final CourseRepository courseRepository;
    private final Response NOT_FOUND_RESPONSE;

    public CourseRegistrationService(CourseRegistrationRepository courseRegistrationRepository, CourseRepository courseRepository) {
        this.courseRegistrationRepository = courseRegistrationRepository;
        this.courseRepository = courseRepository;
        this.NOT_FOUND_RESPONSE = new Response(true, "Course not Found", null);
    }

    public Response findAllCourses(String studentNumber) {
        List<CourseRegistrationDTO> studentCourses = courseRegistrationRepository.findAllByStudentNumber(studentNumber)
                .stream().map(CourseRegistrationMapper.INSTANCE::toCourseRegistrationDTO).collect(Collectors.toList());
        return new Response(false, null, studentCourses);
    }


    public Response findCourseSummary(String courseNumber) {

        Optional<Course> courseOptional = courseRepository.findByNumber(courseNumber);

        if (courseOptional.isEmpty()) {
            return NOT_FOUND_RESPONSE;
        }

        Course course = courseOptional.get();
        List<Double> grades = courseRegistrationRepository.findAllByCourseNumber(course.getNumber())
                .stream().map(CourseRegistration::getGrade).collect(Collectors.toList());
        System.out.println(grades);

        double avg = calculateAverage(grades);
        double median = calculateMedian(grades);
        double highestMark = Collections.max(grades);
        double lowestMark = Collections.min(grades);

        CourseSummaryDTO courseSummary = CourseSummaryDTO.builder()
                .courseNumber(course.getNumber())
                .courseName(course.getName())
                .average(avg)
                .median(median)
                .highestMark(highestMark)
                .lowestMark(lowestMark)
                .build();

        return new Response(false, null, courseSummary);
    }

    private double calculateMedian(List<Double> grades) {
        if (grades.size() < 1) {
            return 0;
        }
        Collections.sort(grades);
        int size = grades.size();
        if (size % 2 == 0)
            return (grades.get(size / 2) + grades.get(size / 2 - 1)) / 2;
        return grades.get(size / 2);
    }

    private double calculateAverage(List<Double> grades) {
        return grades.stream().mapToDouble(x -> x).average().orElse(Double.NaN);
    }
}
