//package com.appoint.application.service;
//
//
//import com.appoint.adapters.dto.request.ScheduleFilterRequest;
//import com.appoint.adapters.enums.ScheduleStatus;
//import com.appoint.application.domain.ScheduleDomain;
//import com.appoint.application.mapper.persistence.SchedulePersistenceMapper;
//import com.appoint.ports.input.ScheduleServicePort;
//import com.appoint.ports.output.SchedulePersistencePort;
//import org.springframework.data.domain.Page;
//import org.springframework.data.domain.Pageable;
//import org.springframework.stereotype.Service;
//
//import java.util.UUID;
//
//@Service
//public class ScheduleJava implements ScheduleServicePort {
//
//    private final SchedulePersistencePort schedulePersistencePort;
//    private final SchedulePersistenceMapper schedulePersistenceMapper;
//
//    public ScheduleJava(
//            SchedulePersistencePort schedulePersistencePort, SchedulePersistenceMapper schedulePersistenceMapper
//    ) {
//        this.schedulePersistencePort = schedulePersistencePort;
//        this.schedulePersistenceMapper = schedulePersistenceMapper;
//    }
//
//    @Override
//    public ScheduleDomain getById(UUID id) {
//        return schedulePersistencePort.getById(id);
//    }
//
//    @Override
//    public Page<ScheduleDomain> getSchedules(ScheduleFilterRequest scheduleFilter, Pageable pageable) {
//        return schedulePersistencePort.getSchedules(scheduleFilter, pageable);
//    }
//
//    @Override
//    public void save(ScheduleDomain scheduleDomain) {
//        schedulePersistencePort.save(schedulePersistenceMapper.toModel(scheduleDomain));
//    }
//
//    @Override
//    public void update(UUID id, ScheduleDomain scheduleDomain) {
//        schedulePersistencePort.update(id, schedulePersistenceMapper.toModel(scheduleDomain));
//    }
//
//    @Override
//    public void updateStatus(UUID id, ScheduleStatus scheduleStatus) {
//        schedulePersistencePort.updateStatus(id, scheduleStatus);
//    }
//}
