package com.spu.OEP.service;

import com.spu.OEP.DTO.*;
import com.spu.OEP.model.*;
import com.spu.OEP.repository.*;
import org.hibernate.sql.ast.tree.expression.Collation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Collection;
import java.util.List;

@Service
public class StudentServices {
    @Autowired
    private CategoryRepo categoryRepo;
    @Autowired
    private CourseRepo courseRepo;
    @Autowired
    private BookmarkRepo bookmarkRepo;
    @Autowired
    private StudentRepo studentRepo;
    @Autowired
    private RateCourseRepo rateCourseRepo;
    @Autowired
    private InstructorRepo instructorRepo;
    @Autowired
    private FollowersRepo followersRepo;
    @Autowired
    private CourseSearchRepo courseSearchRepo;
    @Qualifier("dev-payment-service")
    private IPaymentService iPaymentService;
    @Autowired
    private TransactionRepo transactionRepo;
    @Autowired
    private EnrollmentRepo enrollmentRepo;
    @Autowired
    private CourseRequirementsRepo courseRequirementsRepo;
    @Autowired
    private CourseToolsRepo courseToolsRepo;
    public List<CategoriesDTO> getCategoriesService() {
        return categoryRepo.findAll().stream().map(courseCategories -> CategoriesDTO.builder()
                .categoryId(courseCategories.getCategoryId())
                .categoryName(courseCategories.getCategoryTitle())
                .build()).toList();
    }
    public List<ListCourseDTO> listCoursesByCategoriesService(long categoryId) {
        return categoryRepo.existsById(categoryId)?
                courseRepo.findAllByCourseCategoriesCategoryId(categoryId).stream().map(course ->  ListCourseDTO.builder()
                        .courseId(course.getCourseId())
                        .category(course.getCourseCategories().getCategoryTitle())
                        .title(course.getTitle())
                        .description(course.getDescription())
                        .level(course.getCourseLevel().name())
                        .coverUrl(course.getCoverUrl())
                        .rate(rateCourseRepo.existsByCourseCourseId(course.getCourseId())?rateCourseRepo.findByCourseCourseId(course.getCourseId()).getRate():0)
                        .publishDate(course.getPublishDate()).message("success")
                        .chapters(course.getCourseChapters().size()).build()).toList()
                : List.of(ListCourseDTO.builder().build());
    }
    public String bookmarkCourseService(long courseId, long userId) {
        User user= studentRepo.findByUserId(userId).orElse(null);
        if (user==null){
            return "user not found";
        }
        Course course=courseRepo.findById(courseId).orElse(null);
        if (course==null){
            return "course not found";
        }
        bookmarkRepo.save(BookmarkCourse.builder().course(course).user(user).build());
        return "success";
    }
    public String unMarkCourseService(long courseId, long userId) {
        User user= studentRepo.findByUserId(userId).orElse(null);
        if (user==null){
            return "user not found";
        }
        Course course=courseRepo.findById(courseId).orElse(null);
        if (course==null){
            return "course not found";
        }
        BookmarkCourse bookmarkCourse= bookmarkRepo.findByUserUserId(userId).orElse(null);
        if (bookmarkCourse!=null) {
            bookmarkCourse.setCourse(null);
            bookmarkCourse.setUser(null);
            bookmarkRepo.save(bookmarkCourse);
            bookmarkRepo.deleteById(bookmarkCourse.getBookmarkId());
        }
        return "success";
    }
    public String followInstructorService(long instructorId, long studentId) {
        User student=studentRepo.findByUserId(studentId).orElse(null);
        if (student==null||!student.isEnabled()){
            return "student not found";
        }
        Instructor instructor= instructorRepo.findByUserId(instructorId);
        if (instructor.isEnabled()||instructor.getRole()==null){
            return "instructor not found";
        }
        followersRepo.save(Followers.builder().student(student).instructor(instructor).build());
        return "success";
    }
    public String unFollowInstructorService(long instructorId, long studentId) {
        Followers followers=followersRepo.findByInstructorUserId(instructorId);
        if (followers.getStudent().getUserId()!=studentId){
            return "invalid user";
        }
        followers.setInstructor(null);
        followers.setStudent(null);
        followersRepo.deleteById(followers.getFollowId());
        return "success";
    }
    public List<ListCourseDTO> searchService(SearchDTO searchDTO) {
         return courseSearchRepo.findAllByCriteria(searchDTO).stream()
                 .map(course ->  ListCourseDTO.builder()
                         .courseId(course.getCourseId())
                         .category(course.getCourseCategories().getCategoryTitle())
                         .title(course.getTitle())
                         .description(course.getDescription())
                         .level(course.getCourseLevel().name())
                         .coverUrl(course.getCoverUrl())
                         .rate(rateCourseRepo.findByCourseCourseId(course.getCourseId()).getRate())
                         .publishDate(course.getPublishDate())
                         .chapters(course.getCourseChapters().size()).build())
                 .toList();
    }
    public CourseDetailsDTO showDetailsCourseService(long courseId) {
        Course course =courseRepo.findById(courseId).orElse(null);
        if (course==null){
            return CourseDetailsDTO.builder().message("course not found").build();
        }
        CourseRequirements courseRequirements=courseRequirementsRepo.findByCourseCourseId(course.getCourseId());
        CourseTools courseTools=courseToolsRepo.findByCourseCourseId(course.getCourseId());
        return CourseDetailsDTO.builder()
                .courseId(course.getCourseId()).instructorId(course.getInstructor().getUserId()).title(course.getTitle())
                .description(course.getDescription()).category(course.getCourseCategories().getCategoryTitle())
                .coverUrl(course.getCoverUrl()).chapters(course.getCourseChapters().size()).tools(courseTools.getTools())
                .requirements(courseRequirements.getRequirements()).price(course.getPrice())
                .rate(rateCourseRepo.findByCourseCourseId(course.getCourseId()).getRate())
                .message("success")
                .build();
    }
    public Object enrollCourseService(long studentId, long courseId, PaymentDTO paymentDTO) {
        User student=studentRepo.findByUserId(studentId).orElse(null);
        if (student==null){
            return "user not found";
        }
        Course course=courseRepo.findById(courseId).orElse(null);
        if (course==null){
            return "course not found";
        }
        paymentDTO.setAmount(course.getPrice());
        Transaction transaction= iPaymentService.handlePaymentProcess(paymentDTO);
        enrollmentRepo.save(Enrollment.builder().student(student).course(course).build());
        return "success";
    }
    public List<ListCourseDTO> viewBookMarkedCoursesService(long userId) {
       return bookmarkRepo.findByUserUserId(userId).stream()
               .map(bookmarkCourse ->ListCourseDTO.builder().courseId(bookmarkCourse.getCourse().getCourseId()).title(bookmarkCourse.getCourse().getTitle())
                       .description(bookmarkCourse.getCourse().getDescription())
                       .level(bookmarkCourse.getCourse().getCourseLevel().name())
                       .category(bookmarkCourse.getCourse().getCourseCategories().getCategoryTitle())
                       .chapters(bookmarkCourse.getCourse().getCourseChapters().size())
                       .coverUrl(bookmarkCourse.getCourse().getCoverUrl())
                       .publishDate(bookmarkCourse.getCourse().getPublishDate())
                       .rate(rateCourseRepo.existsByCourseCourseId(bookmarkCourse.getCourse().getCourseId())?rateCourseRepo.findByCourseCourseId(bookmarkCourse.getCourse().getCourseId()).getRate():0).message("success")
                       .build())
               .toList();
    }
    public List<ListCourseDTO> viewEnrolledCoursesService(long userId) {
        User student=studentRepo.findByUserId(userId).orElse(null);
        if (student==null){
            return List.of(ListCourseDTO.builder().message("user not found").build());
        }
        List<Enrollment> enrollments= enrollmentRepo.findAllByStudentUserId(userId);
        return enrollments.stream().map(enrollment -> ListCourseDTO.builder().title(enrollment.getCourse().getTitle())
                .description(enrollment.getCourse().getDescription())
                .level(enrollment.getCourse().getCourseLevel().name())
                .category(enrollment.getCourse().getCourseCategories().getCategoryTitle())
                .chapters(enrollment.getCourse().getCourseChapters().size())
                .coverUrl(enrollment.getCourse().getCoverUrl())
                .publishDate(enrollment.getCourse().getPublishDate())
                .rate(rateCourseRepo.findByCourseCourseId(enrollment.getCourse().getCourseId()).getRate()).message("success")
                .build()).toList();
    }

    public GetQuizResponseDTO takeQuiz(long chapterId) {
        QuizManagementService quizManagementService=new QuizManagementService();
        return quizManagementService.getQuizService(chapterId);
    }
    public InstructorProfileDTO getInstructorProfileService(long instructorId) {
        AccountManagementService accountManagementService=new AccountManagementService();
        ShowProfileDTO userProfile=accountManagementService.getProfileService(instructorId);
        Collection<ListCourseDTO> listCourseDTOS= courseRepo.findAllByInstructorUserId(instructorId).stream().map(course -> ListCourseDTO.builder()
                .title(course.getTitle())
                .publishDate(course.getPublishDate())
                .description(course.getDescription())
                .chapters(course.getCourseChapters().size())
                .category(course.getCourseCategories().getCategoryTitle())
                .coverUrl(course.getCoverUrl())
                .rate(rateCourseRepo.findByCourseCourseId(course.getCourseId()).getRate())
                .build())
                .toList();
        int followers= followersRepo.findAllByInstructorUserId(instructorId).size();
        return InstructorProfileDTO.builder()
                .showProfileDTO(userProfile)
                .followers(followers)
                .listCourseDTOS(listCourseDTOS)
                .build();
    }

//    public Object getCourseEnrolments(long courseId) {
//        Course course =courseRepo.findById(courseId).orElse(null);
//        if (course==null){
//            throw  new IllegalArgumentException();
//        }
//        List<Enrollment> enrollments = enrollmentRepo.findAllByCourseCourseId(courseId);
//
//
//        return  ;
//
//
//    }
}
