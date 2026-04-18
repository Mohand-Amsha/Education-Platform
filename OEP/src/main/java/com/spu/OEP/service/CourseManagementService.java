package com.spu.OEP.service;
import com.spu.OEP.DTO.*;
import com.spu.OEP.model.*;
import com.spu.OEP.repository.*;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import java.io.IOException;
import java.util.*;

@Service
public class CourseManagementService {
    @Autowired
    CategoryRepo categoryRepo;
    @Autowired
    CourseRepo courseRepo;
    @Autowired
    ChapterSessionRepo chapterSessionRepo;
    @Autowired
    CourseRequirementsRepo courseRequirementsRepo;
    @Autowired
    CourseToolsRepo courseToolsRepo;
    @Autowired
    ApplicationContext context;
    @Autowired
    RateCourseRepo rateCourseRepo;
    @Autowired
    CloudinaryService iCloudStorage;
    @Autowired
    CourseCategoriesRepo courseCategoriesRepo;
    @Autowired
    CourseChapterRepo courseChapterRepo;
    public PostCourseDTO createCourseService(PostCourseDTO postCourseDTO) throws Exception {
        if(postCourseDTO==null||postCourseDTO.getInstructorId()<=0||postCourseDTO.getTitle()==null){
            return PostCourseDTO.builder().message("invalid input").build();
        }
        if(context.getBean(InstructorRepo.class).existsById(postCourseDTO.getInstructorId())){
            CourseCategories courseCategories=categoryRepo.existsByCategoryTitle(postCourseDTO.getCategory())?categoryRepo.findByCategoryTitle(postCourseDTO.getCategory()):categoryRepo.save(CourseCategories.builder().categoryTitle(postCourseDTO.getCategory()).build());
            try{
                Course course= courseRepo.save(Course.builder()
                        .title(postCourseDTO.getTitle())
                        .description(postCourseDTO.getDescription())
                        .courseLevel(postCourseDTO.getLevel())
                        .instructor((Instructor) context.getBean(InstructorRepo.class).findById(postCourseDTO.getInstructorId()).orElse(new Instructor()))
                        .courseCategories(categoryRepo.findByCategoryTitle(courseCategories.getCategoryTitle()))
                        .build());
                 CourseRequirements courseRequirements= courseRequirementsRepo.save(CourseRequirements.builder().requirements(postCourseDTO.getRequirements()).course(course).build());
                CourseTools courseTools= courseToolsRepo.save(CourseTools.builder().tools(postCourseDTO.getTools()).course(course).build());
                 return PostCourseDTO.builder().title(course.getTitle())
                         .level(course.getCourseLevel())
                         .description(course.getDescription())
                         .tools(courseTools.getTools())
                         .category(courseCategories.getCategoryTitle())
                         .instructorId(course.getInstructor().getUserId())
                         .requirements(courseRequirements.getRequirements())
                         .message("success")
                         .build();
            }catch (Exception e){
                throw new Exception("Error while saving:"+e.getMessage());
            }
        }
        return PostCourseDTO.builder().message("fail to post course").build();
    }
    public Collection<DeleteCourseResponseDTO> deletePostedCourseService(long courseId) throws Exception {
        Course course=courseRepo.findById(courseId).orElse(new Course());
        if(course.getInstructor().getUserId()>0){
            try{
                courseRepo.deleteById(courseId);
              return courseRepo.findAllByInstructorUserId(course.getInstructor().getUserId()).stream().map(
                      listCourse -> DeleteCourseResponseDTO.builder()
                              .title(listCourse.getTitle())
                              .description(listCourse.getDescription())
                              .instructorId(listCourse.getInstructor().getUserId())
                              .level(listCourse.getCourseLevel())
                              .courseId(listCourse.getCourseId())
                              .category(listCourse.getCourseCategories().getCategoryTitle()).message("success")
                              .build()
              ).toList();
            }catch (Exception e){
                throw new Exception("Error while deleting course: "+e.getMessage());
            }
        }
        else
         return courseRepo.findAllByInstructorUserId(course.getInstructor().getUserId()).stream().map(
                listCourse -> DeleteCourseResponseDTO.builder()
                        .title(listCourse.getTitle())
                        .description(listCourse.getDescription())
                        .instructorId(listCourse.getInstructor().getUserId())
                        .level(listCourse.getCourseLevel())
                        .courseId(listCourse.getCourseId())
                        .category(listCourse.getCourseCategories().getCategoryTitle()).message("fail")
                        .build()
        ).toList();
    }
    public UpdateCourseResponseDTO updateCourseService(UpdateCourseDTO updateCourseDTO) throws Exception {
        if(updateCourseDTO==null||updateCourseDTO.getCourseId()<=0||
                updateCourseDTO.getTitle() == null||updateCourseDTO.getCategory()==null){
            return UpdateCourseResponseDTO.builder().message("invalid input").build();
        }
        if (!courseRepo.existsById(updateCourseDTO.getCourseId())){
            return UpdateCourseResponseDTO.builder().message("invalid course").build();
        }
        courseRequirementsRepo.updateByCourseCourseId(updateCourseDTO.getCourseId(),updateCourseDTO.getRequirements());
        courseRepo.updateByCourseCategoriesByCourseId(updateCourseDTO.getCourseId(),updateCourseDTO.getCategory());
        courseToolsRepo.updateByCourseCourseId(updateCourseDTO.getCourseId(),updateCourseDTO.getTools());
        courseRepo.updateById(updateCourseDTO.getCourseId(),updateCourseDTO.getTitle(),
                updateCourseDTO.getDescription(),updateCourseDTO.getLevel());
        Course course =courseRepo.findById(updateCourseDTO.getCourseId()).orElse(null);
        if (course==null){
            return UpdateCourseResponseDTO.builder().message("course not found").build();
        }
        ArrayList<String> tools=new ArrayList<>();
        ArrayList<String>requirements=new ArrayList<>();
        for (CourseTools c: course.getCourseTools()) {
            tools.addAll(c.getTools());
        }
        for (CourseRequirements r:course.getCourseRequirements()) {
            requirements.addAll(r.getRequirements());
        }
        return UpdateCourseResponseDTO.builder()
                .courseId(course.getCourseId())
                .title(course.getTitle())
                .description(course.getDescription())
                .category(course.getCourseCategories().getCategoryTitle())
                .tools(tools)
                .requirements(requirements)
                .level(course.getCourseLevel())
                .message("success")
                .build();
    }
    public String rateCourseService(RateCourseDTO rateCourseDTO) {
        if(rateCourseDTO.getCourseId()<=0||rateCourseDTO.getUserId()<=0){
            return "invalid input";
        }
        if(context.getBean(AccountRepo.class).existsById(rateCourseDTO.getUserId())&&courseRepo.existsById(rateCourseDTO.getCourseId())){
            CourseRate rate= rateCourseRepo.findByCourseCourseId(rateCourseDTO.getCourseId());
            if(rate==null){
                rateCourseRepo.save(CourseRate.builder().course(courseRepo.findById(rateCourseDTO.getCourseId()).orElse(null))
                        .rate(rateCourseDTO.getRate()).numberOfRatedStudents(1).build());
            }
            else if (rate.getNumberOfRatedStudents()>0){
                rate.setNumberOfRatedStudents(rate.getNumberOfRatedStudents()+1);
                rate.setRate((((rate.getRate())+(rateCourseDTO.getRate()))/rate.getNumberOfRatedStudents()));//todo
                rate.setCourse(courseRepo.findById(rateCourseDTO.getCourseId()).orElse(new Course()));
                rateCourseRepo.save(rate);
            }
            else {
                return "course not found";
            }
            return "success";
        }
        return "fail";
    }
    public DisplayRateDTO displayCourseRateService(long courseId){
        if(courseId<=0){
            return new DisplayRateDTO();
        }try {
            CourseRate courseRate=rateCourseRepo.findByCourseCourseId(courseId);
            return DisplayRateDTO.builder().rate(courseRate.getRate()).numberOfRatedStudents(courseRate.getNumberOfRatedStudents()).build();
        }catch (Exception e){
            System.out.print(e.getMessage());
            return new DisplayRateDTO();
        }

    }
    public List<Map<String, String>> showCourseCategories() {
      List<CourseCategories> courseCategories= courseCategoriesRepo.findAll();
        Map<String,String> showCourseCategories = new HashMap<>();
        List<Map<String,String>>result=new ArrayList<>();
        for (CourseCategories courseCategories1: courseCategories) {
            showCourseCategories.put("category id",courseCategories1.getCategoryId()+"");
            showCourseCategories.put("category",courseCategories1.getCategoryTitle()+"");
            result.add(showCourseCategories);
//             showCourseCategories.add(ShowCourseCategories.builder().
//                    categoryTitle(courseCategories1.getCategoryTitle()).categoryId(courseCategories1.getCategoryId()).build());
        }

        return result;
    }
    public ShowCourseDTO showCourseService(long courseId) {
        if (courseId <= 0) {
            return ShowCourseDTO.builder().requestMessage("invalid course id").build();
        }
        try {

            Course course= courseRepo.findById(courseId)
                    .orElse(null);
            if (course==null)
            {
                return ShowCourseDTO.builder().requestMessage("course not found").build();
            }
            ArrayList<String> tools=new ArrayList<>();
            ArrayList<String>requirements=new ArrayList<>();
            for (CourseTools c: course.getCourseTools()) {
                tools.addAll(c.getTools());
            }
            for (CourseRequirements r:course.getCourseRequirements()) {
                requirements.addAll(r.getRequirements());
            }
            return ShowCourseDTO.builder()
                    .courseId(course.getCourseId())
                    .title(course.getTitle())
                    .description(course.getDescription())
                    .publishDate(course.getPublishDate())
                    .instructorId(course.getInstructor().getUserId())
                    .instructorImageUrl(course.getInstructor().getUserImg() != null ? course.getInstructor().getUserImg().getImageUrl(): null)
                    .instructorFullName(course.getInstructor().getFirstName() + " " + course.getInstructor().getLastName())
                    .category(course.getCourseCategories().getCategoryTitle())
                    .level(course.getCourseLevel())
                    .courseRate(displayCourseRateService(course.getCourseId()))
                    .coverUrl(course.getCoverUrl())
                    .coverPublicId(course.getCoverPublicId())
                    .playListId(course.getCoursePlayList() != null ? course.getCoursePlayList().getCoursePlayListId() : 0)
                    .tools(tools)
                    .requirements(requirements)
                    .requestMessage("success")
                    .build();
        }catch (Exception e){
            return ShowCourseDTO.builder().requestMessage("error while getting course data "+e.getMessage()).build();
        }
    }
    public List<ShowPostedCourseDTO> showPostedCourse(long userId){
        List<ShowPostedCourseDTO> showPostedCourse=new ArrayList<>();
        if(userId<=0){
            showPostedCourse.add(ShowPostedCourseDTO.builder().requestMessage("invalid user id").build());
            return showPostedCourse;
        }
        Collection<Course> courses= courseRepo.findAllByInstructorUserId(userId);
        for (Course course:courses) {
            showPostedCourse.add(ShowPostedCourseDTO.builder().courseId(course.getCourseId())
                    .title(course.getTitle())
                    .category(course.getCourseCategories().getCategoryTitle())
                    .coverUrl(course.getCoverUrl())
                    .coverPublicId(course.getCoverPublicId())
                    .rate(displayCourseRateService(course.getCourseId()).getRate())
                    .publishDate(course.getPublishDate())
                    .requestMessage("success").build());
        }
        return showPostedCourse;
    }
    public String uploadCourseCoverService(long courseId, MultipartFile cover) throws Exception {
        if (!courseRepo.existsById(courseId)){
            throw new IllegalArgumentException("invalid input");
        }
        Map<String,String> response= iCloudStorage.uploadFile(cover);

        if (response.get("publicId")!=null&&response.get("url")!=null){
            courseRepo.updateByCourseId(courseId,response.get("publicId"),response.get("url"));
            return response.get("url");

        }
        else
            throw new Exception("failed to upload cover");

    }
    public String createChapterService(CreateChapterDTO createChapterDTO) {
        try {
            Course course=courseRepo.findById(createChapterDTO.getCourseId()).orElse(null);
            if (course==null)
                return "invalid course";

            courseChapterRepo.save(CourseChapter.builder()
                    .title(createChapterDTO.getTitle())
                    .description(createChapterDTO.getDescription())
                    .goals(createChapterDTO.getGoals()).course(course)
                    .build());

            return "success";
        }catch (Exception e){
            return "CRUD exception" +e.getMessage();
        }
    }
    public ArrayList<CourseChapterDTO> deleteChapterService(long chapterId) throws Exception {
        CourseChapter courseChapter=courseChapterRepo.findById(chapterId).orElse(null);
        if (courseChapter!=null){
            iCloudStorage.deleteFile(courseChapter.getCoverPublicId(),"image");
            courseChapterRepo.deleteById(chapterId);
            ArrayList<CourseChapterDTO> courseChapterDTOS=new ArrayList<>();
            courseChapterRepo.findByCourseCourseId(courseChapter.getCourse().getCourseId()).forEach(chapter ->courseChapterDTOS.add(CourseChapterDTO.builder()
                    .chapterId(chapter.getChapterId())
                            .title(chapter.getTitle())
                            .description(chapter.getDescription())
                            .goals(chapter.getGoals())
                            .duration(chapter.getDuration())
                    .build()) );
            return courseChapterDTOS;
        }
        else
            throw new  IllegalArgumentException("invalid chapter");
    }
    public EditChapterResponseDTO editChapterService(EditChapterDTO editChapterDTO) throws Exception {
       CourseChapter courseChapter= courseChapterRepo.findById(editChapterDTO.getChapterId()).orElse(null);
       if (courseChapter!=null){
           try {
               courseChapterRepo.updateByChapterId(courseChapter.getChapterId(),editChapterDTO.getTitle(),editChapterDTO.getDescription(),
                       editChapterDTO.getDuration(),editChapterDTO.getGoals());
               CourseChapter updatedCourseChapter=courseChapterRepo.findById(editChapterDTO.getChapterId()).orElse(null);
               if (updatedCourseChapter==null)
                    return EditChapterResponseDTO.builder().message("fail").build();
               else
                    return EditChapterResponseDTO.builder()
                       .chapterId(updatedCourseChapter.getChapterId())
                       .title(updatedCourseChapter.getTitle())
                       .description(updatedCourseChapter.getDescription())
                       .duration(updatedCourseChapter.getDuration())
                       .coverUrl(updatedCourseChapter.getCoverUrl())
                       .coverPublicId(updatedCourseChapter.getCoverPublicId())
                       .chapterSession(updatedCourseChapter.getChapterSession())
                       .goals(updatedCourseChapter.getGoals())
                       .message("success")
                       .build();
           }catch (Exception e){
               throw new Exception("Error while editing chapter");
           }
       }
       return  EditChapterResponseDTO.builder().message("fail due to invalid chapter id").build();
    }
    public List<CourseChapterResponseDTO> listChaptersService(long courseId) {
        Course course= courseRepo.findById(courseId).orElse(null);
        if (course!=null){
           return courseChapterRepo.findAllByCourseCourseId(courseId)
                   .stream()
                   .map(courseChapter -> CourseChapterResponseDTO.builder()
                           .chapterId(courseChapter.getChapterId())
                           .title(courseChapter.getTitle())
                           .description(courseChapter.getDescription())
                           .coverUrl(courseChapter.getCoverUrl())
                           .duration(courseChapter.getDuration())
                           .goals(courseChapter.getGoals())
                           .build()).toList();
        }
        return List.of(CourseChapterResponseDTO.builder().build());
    }
    public UploadSessionResponseDTO uploadSessionService(long chapterId, MultipartFile session) throws IOException {
        if (!courseChapterRepo.existsById(chapterId)){
            return UploadSessionResponseDTO.builder().message("chapter not found").build();
        }
        Map<String,String>uploadResponse=iCloudStorage.uploadFile(session);
          ChapterSession chapterSession= chapterSessionRepo.save(ChapterSession.builder()
                  .URL(uploadResponse.get("url")).publicId(uploadResponse.get("publicId"))
                  .contentType(session.getContentType()).size(session.getSize()).build());
         courseChapterRepo.UpdateByChapterId(chapterId, chapterSession);
        CourseChapter courseChapter=courseChapterRepo.findById(chapterId).orElse(null);
        if (courseChapter==null)
            return UploadSessionResponseDTO.builder().message("fail").build();
        else
            return UploadSessionResponseDTO.builder()
                .sessionId(courseChapter.getChapterSession().getCourseSessionId())
                .chapterId(courseChapter.getChapterId())
                    .url(courseChapter.getChapterSession().getURL())
                    .publicId(courseChapter.getChapterSession().getPublicId())
                .message("success").build();
    }
    public Object deleteSessionService(long sessionId) throws Exception {
        ChapterSession chapterSession=chapterSessionRepo.findById(sessionId).orElse(null);
        if (chapterSession==null){
            return "fail";
        }
        iCloudStorage.deleteFile(chapterSession.getPublicId(),"video");
        chapterSessionRepo.deleteById(sessionId);
        return "success";// TODO: need to be reviewed
    }
    public GetChapterResponseDTO getChapterService(long chapterId) {
        CourseChapter courseChapter=courseChapterRepo.findById(chapterId).orElse(new CourseChapter());
        return GetChapterResponseDTO.builder()
                .chapterId(courseChapter.getChapterId())
                .title(courseChapter.getTitle())
                .description(courseChapter.getDescription())
                .duration(courseChapter.getDuration())
                .goals(courseChapter.getGoals())
                .coverURL(courseChapter.getCoverUrl())
                .chapterSession(courseChapter.getChapterSession())
                .message("success")
                .build();
    }
    public String uploadChapterCoverService(long chapterId, MultipartFile cover) throws IOException {
        if (!courseChapterRepo.existsById(chapterId)){
            return"invalid chapter";
        }
        Map<String,String> response= iCloudStorage.uploadFile(cover);
        if (response.get("publicId")!=null&&response.get("url")!=null){
            courseChapterRepo.updateById(chapterId,response.get("publicId"),response.get("url"));
            return response.get("url");

        }
        else
            return  "failed to upload cover";

    }

    public String deleteChapterCoverService(long chapterId) throws IOException {
        CourseChapter courseChapter=courseChapterRepo.findById(chapterId).orElse(null);
        if (courseChapter==null)
            return "invalid chapter";
        String publicId=courseChapter.getCoverPublicId();
        iCloudStorage.deleteFile(publicId,"image");
        courseChapterRepo.updateById(chapterId,null,null);
        return "success";
    }

    public String deleteCourseCoverService(long courseId) throws IOException {
        Course course= courseRepo.findById(courseId).orElse(null);
        if (course==null){
            return "invalid course";
        }
        if (course.getCoverPublicId()!=null){
            iCloudStorage.deleteFile(course.getCoverPublicId(),"image");
        }
        course.setCoverPublicId(null);
        course.setCoverUrl(null);
        courseRepo.save(course);
        return "success";
    }
}
