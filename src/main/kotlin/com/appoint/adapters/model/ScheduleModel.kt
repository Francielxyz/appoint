package com.appoint.adapters.model

import com.appoint.adapters.enums.ScheduleStatus
import com.appoint.adapters.model.common.AuditoriaModel
import jakarta.persistence.*
import org.hibernate.annotations.UuidGenerator
import java.time.LocalDateTime
import java.util.*

@Entity
@Table(name = "schedules")
class ScheduleModel(

    @Id
    @GeneratedValue
    @UuidGenerator
    @Column(name = "id", nullable = false, updatable = false)
    var id: UUID? = null,

    @Column(name = "name", nullable = false, length = 255)
    var name: String? = null,

    @Column(name = "telephone", nullable = false, length = 11)
    var telephone: String? = null,

    @Column(name = "scheduling_date_time", nullable = false)
    var schedulingDateTime: LocalDateTime? = null,

    @Column(name = "status", nullable = false)
    @Enumerated(EnumType.STRING)
    var status: ScheduleStatus? = null,

    @ManyToOne
    @JoinColumn(name = "id_tenant", nullable = false, referencedColumnName = "id")
    var tenant: TenantModel? = null,

    ) : AuditoriaModel() {

    fun update(schedule: ScheduleModel) {
        name = schedule.name
        telephone = schedule.telephone
    }
}