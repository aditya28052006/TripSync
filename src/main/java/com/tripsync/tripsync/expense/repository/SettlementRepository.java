package com.tripsync.tripsync.expense.repository;

import com.tripsync.tripsync.expense.entity.Settlement;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Set;

public interface SettlementRepository extends JpaRepository<Settlement,Long> {
    List<Settlement> findByTripIdOrderBySettleAtDesc(Long tripId);
    List<Settlement> findByTripIdAndPayerId(Long tripId,Long payerId);
    List<Settlement> findByTripIdAndPayeeId(Long tripId,Long payeeId);
}
