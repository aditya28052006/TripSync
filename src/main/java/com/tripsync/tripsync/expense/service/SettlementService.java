package com.tripsync.tripsync.expense.service;

import com.tripsync.tripsync.expense.dto.CreateSettlementRequest;
import com.tripsync.tripsync.expense.entity.Settlement;
import com.tripsync.tripsync.expense.repository.SettlementRepository;
import com.tripsync.tripsync.trip.entity.Trip;
import com.tripsync.tripsync.trip.repository.TripMemberRepository;
import com.tripsync.tripsync.trip.repository.TripRepository;
import com.tripsync.tripsync.user.entity.User;
import com.tripsync.tripsync.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class SettlementService {
    private final SettlementRepository settlementRepository;
    private final TripRepository tripRepository;
    private final TripMemberRepository tripMemberRepository;
    private final UserRepository userRepository;

    @Transactional
    public Settlement createSettlement(Long tripId, Long payerId, CreateSettlementRequest request){
        if (payerId.equals(request.payeeId())) throw new IllegalArgumentException("Payer and Payee cannot be same");
        Trip trip=tripRepository.findById(tripId)
                .orElseThrow(()->new IllegalArgumentException("Trip Not Found"));
        if(!tripMemberRepository.existsByTripIdAndUserId(tripId,payerId)) throw new IllegalArgumentException("Payer is not a member of this trip");
        if(!tripMemberRepository.existsByTripIdAndUserId(tripId, request.payeeId())) throw new IllegalArgumentException("Payee is not a member of this trip");
        User payer=userRepository.findById(payerId)
                .orElseThrow(()-> new IllegalArgumentException("Payer not found"));
        User payee=userRepository.findById(request.payeeId())
                .orElseThrow(()-> new IllegalArgumentException("Payee not found"));

        Settlement settlement=new Settlement();
        settlement.setTrip(trip);
        settlement.setPayer(payer);
        settlement.setPayee(payee);
        settlement.setAmount(request.amount());
        settlement.setNote(request.note());
        return settlementRepository.save(settlement);
    }

}
