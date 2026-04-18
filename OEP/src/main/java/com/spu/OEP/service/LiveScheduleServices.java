package com.spu.OEP.service;

import com.spu.OEP.DTO.CreateScheduleDTO;
import com.spu.OEP.DTO.CreateScheduleResponse;
import com.spu.OEP.DTO.UpdateScheduleDTO;
import com.spu.OEP.model.Instructor;
import com.spu.OEP.model.LiveSchedule;
import com.spu.OEP.repository.InstructorRepo;
import com.spu.OEP.repository.LiveScheduleRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LiveScheduleServices {
    @Autowired
    private InstructorRepo instructorRepo;
    @Autowired
    private LiveScheduleRepo liveScheduleRepo;
    public CreateScheduleResponse createLiveScheduleService(CreateScheduleDTO createScheduleDTO) {
        Instructor instructor=instructorRepo.findByUserId(createScheduleDTO.getUserId());
        if (instructor==null){
            return CreateScheduleResponse.builder().message("user not found").build();
        }
        if (createScheduleDTO.getBeganDate().isAfter(createScheduleDTO.getEndDate())){
            return CreateScheduleResponse.builder().message("invalid timing").build();
        }
        LiveSchedule liveSchedule= liveScheduleRepo.save(LiveSchedule.builder().title(createScheduleDTO.getTitle())
                .beganDate(createScheduleDTO.getBeganDate()).endDate(createScheduleDTO.getEndDate())
                .duration(createScheduleDTO.getEndDate().minusHours(createScheduleDTO.getBeganDate().getHour())).agenda(createScheduleDTO.getAgenda())
                .instructor(instructor).build());
        return CreateScheduleResponse.builder().scheduleId(liveSchedule.getLiveScheduleId())
                .instructorId(liveSchedule.getInstructor().getUserId()).title(liveSchedule.getTitle())
                .duration(liveSchedule.getDuration()).endDate(liveSchedule.getEndDate())
                .beganDate(liveSchedule.getBeganDate()).agenda(liveSchedule.getAgenda()).message("success").build();
    }

    public Object deleteLiveScheduleService(long scheduleId) {
        LiveSchedule liveSchedule=liveScheduleRepo.findById(scheduleId).orElse(null);
        if (liveSchedule==null){
            return "not found";
        }
        liveSchedule.setInstructor(null);
        liveScheduleRepo.save(liveSchedule);
        liveScheduleRepo.deleteById(scheduleId);
        return "success";
    }

    public Object updateLiveSchedule(UpdateScheduleDTO updateScheduleDTO) {
        LiveSchedule liveSchedule=liveScheduleRepo.findById(updateScheduleDTO.getScheduleId()).orElse(null);
        if (liveSchedule==null){
            return CreateScheduleResponse.builder().message("not found").build();
        }
        LiveSchedule updatedLiveSchedule= liveScheduleRepo.save(LiveSchedule.builder()
                .title(updateScheduleDTO.getTitle())
                .instructor(liveSchedule.getInstructor())
                .duration(updateScheduleDTO.getEndDate().minusHours(updateScheduleDTO.getBeganDate().getHour()))
                .beganDate(updateScheduleDTO.getBeganDate())
                .endDate(updateScheduleDTO.getEndDate())
                .agenda(updateScheduleDTO.getAgenda())
                .build());
         return CreateScheduleResponse.builder().scheduleId(updatedLiveSchedule.getLiveScheduleId())
                .instructorId(updatedLiveSchedule.getInstructor().getUserId()).title(updatedLiveSchedule.getTitle())
                .duration(updatedLiveSchedule.getDuration()).endDate(updatedLiveSchedule.getEndDate())
                .beganDate(updatedLiveSchedule.getBeganDate()).agenda(updatedLiveSchedule.getAgenda()).message("success").build();
    }

    public Object getLiveSchedule(long scheduleId) {
        LiveSchedule liveSchedule=liveScheduleRepo.findById(scheduleId).orElse(null);
        if (liveSchedule==null){
            return CreateScheduleResponse.builder().message("not found").build();
        }
        return CreateScheduleResponse.builder().scheduleId(liveSchedule.getLiveScheduleId())
                .instructorId(liveSchedule.getInstructor().getUserId()).title(liveSchedule.getTitle())
                .duration(liveSchedule.getDuration()).endDate(liveSchedule.getEndDate())
                .beganDate(liveSchedule.getBeganDate()).agenda(liveSchedule.getAgenda()).message("success").build();
    }

    public List<CreateScheduleResponse> listLiveSchedulesService(long userId) {
        Instructor instructor=instructorRepo.findByUserId(userId);
        if (instructor==null){
            return List.of(CreateScheduleResponse.builder().message("not found").build());
        }
        return liveScheduleRepo.findAllByInstructorUserId(userId).stream().map(liveSchedule -> CreateScheduleResponse.builder().scheduleId(liveSchedule.getLiveScheduleId())
                .instructorId(liveSchedule.getInstructor().getUserId()).title(liveSchedule.getTitle())
                .duration(liveSchedule.getDuration()).endDate(liveSchedule.getEndDate())
                .beganDate(liveSchedule.getBeganDate()).agenda(liveSchedule.getAgenda()).message("success").build()).toList();
    }
}
