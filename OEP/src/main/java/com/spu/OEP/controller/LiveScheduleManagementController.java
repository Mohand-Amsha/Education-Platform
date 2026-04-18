package com.spu.OEP.controller;

import com.spu.OEP.DTO.CreateScheduleDTO;
import com.spu.OEP.DTO.UpdateScheduleDTO;
import com.spu.OEP.service.LiveScheduleServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("live/schedule")
public class LiveScheduleManagementController {
    @Autowired
    private LiveScheduleServices liveScheduleServices;
    @PostMapping("create/schedule")
    public ResponseEntity<?>createLiveSchedule(@RequestBody CreateScheduleDTO createScheduleDTO){
        return ResponseEntity.ok(liveScheduleServices.createLiveScheduleService(createScheduleDTO));
    }
    @DeleteMapping("delete/schedule/{scheduleId}")
    public ResponseEntity<?>deleteLiveSchedule(@PathVariable long scheduleId){
        return ResponseEntity.ok(liveScheduleServices.deleteLiveScheduleService(scheduleId));
    }
    @PostMapping("update/schedule")
    public ResponseEntity<?>updateLiveSchedule(@RequestBody UpdateScheduleDTO updateScheduleDTO){
        return ResponseEntity.ok(liveScheduleServices.updateLiveSchedule(updateScheduleDTO));
    }
    @GetMapping("get/{scheduleId}")
    public ResponseEntity<?>getLiveSchedule(@PathVariable long scheduleId){
        return ResponseEntity.ok(liveScheduleServices.getLiveSchedule(scheduleId));
   }
    @GetMapping("list/{userId}")
    public ResponseEntity<?>listLiveSchedules(@PathVariable long userId){
        return ResponseEntity.ok(liveScheduleServices.listLiveSchedulesService(userId));
   }

}
