package com.appoint.adapters.outbound.repository.specification

import com.appoint.adapters.dto.request.ScheduleFilterRequest
import com.appoint.adapters.enums.ScheduleStatus
import com.appoint.adapters.model.ScheduleModel
import jakarta.persistence.criteria.Predicate
import org.springframework.data.jpa.domain.Specification

object ScheduleSpecification {

    fun withFilters(filter: ScheduleFilterRequest): Specification<ScheduleModel> {
        return Specification { root, _, cb ->
            val predicates = mutableListOf<Predicate>()

            filter.name
                ?.takeIf { it.isNotBlank() }
                ?.let {
                    predicates += cb.like(
                        cb.lower(root.get("name")),
                        "%${it.lowercase()}%"
                    )
                }

            filter.telephone
                ?.takeIf { it.isNotBlank() }
                ?.let {
                    predicates += cb.like(
                        root.get("telephone"),
                        "%$it%"
                    )
                }

            filter.startDate
                ?.let {
                    predicates += cb.greaterThanOrEqualTo(
                        root.get("schedulingDateTime"),
                        it
                    )
                }

            filter.endDate
                ?.let {
                    predicates += cb.lessThanOrEqualTo(
                        root.get("schedulingDateTime"),
                        it
                    )
                }

            filter.status
                ?.takeIf { it.isNotEmpty() }
                ?.let {
                    predicates += root.get<ScheduleStatus>("status").`in`(it)
                }

            filter.search
                ?.takeIf { it.isNotBlank() }
                ?.let {
                    val search = "%${it.lowercase()}%"

                    predicates += cb.or(
                        cb.like(
                            cb.lower(root.get("name")),
                            search
                        ),
                        cb.like(
                            root.get("telephone"),
                            search
                        )
                    )

                    ScheduleStatus.entries
                        .firstOrNull { entries ->
                            entries.name.contains(it, ignoreCase = true)
                        }
                        ?.let { status ->
                            predicates += cb.equal(root.get<ScheduleStatus>("status"), status)
                        }
                }

            cb.and(*predicates.toTypedArray())
        }
    }
}