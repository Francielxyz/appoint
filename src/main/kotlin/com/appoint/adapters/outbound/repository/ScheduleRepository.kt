package com.appoint.adapters.outbound.repository

import com.appoint.adapters.enums.ScheduleStatus
import com.appoint.adapters.model.ScheduleModel
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.jpa.repository.JpaSpecificationExecutor
import org.springframework.data.jpa.repository.Modifying
import org.springframework.data.jpa.repository.Query
import java.util.*

interface ScheduleRepository : JpaRepository<ScheduleModel, UUID>, JpaSpecificationExecutor<ScheduleModel> {

    @Modifying
    @Query("""update ScheduleModel set status = :status where id = :id""")
    fun updateStatus(id: UUID, status: ScheduleStatus)

}