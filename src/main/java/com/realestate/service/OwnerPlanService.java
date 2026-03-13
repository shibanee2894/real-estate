package com.realestate.service;

import com.realestate.entity.OwnerPlan;
import com.realestate.repository.PlanRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
public class OwnerPlanService {
    @Autowired
    private PlanRepository planRepository;


    public OwnerPlan subscribeOwnerPlan(long userId, int duration) {
        OwnerPlan ownerPlan = new OwnerPlan();
        ownerPlan.setUserId(userId);
        ownerPlan.setSubscriptionActive(true);
        ownerPlan.setSubscriptionActiveDate(LocalDate.now());
        ownerPlan.setSubscriptionExpiryDate(LocalDate.now().plusDays(duration));
        ownerPlan.setPlanValidityDays(duration);
        return planRepository.save(ownerPlan);
    }

    public OwnerPlan getOwnerPlan(long ownerPlanId) {
        return planRepository.findById(ownerPlanId).orElse(null);
    }


}
