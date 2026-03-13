package com.realestate.controller;

import com.realestate.entity.BuyersPlan;
import com.realestate.exception.ResourceNotFoundException;
import com.realestate.payload.BuyersPlanDto;
import com.realestate.service.BuyersPlanService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.NoSuchElementException;

@RestController
@RequestMapping("/api/buyers-plans")
public class BuyersPlanController {

    @Autowired
    private BuyersPlanService buyersPlanService;



    @PostMapping
    public BuyersPlanDto createPlan(@RequestBody BuyersPlanDto buyersPlanDto) {
        return buyersPlanService.createPlan(buyersPlanDto);
    }

    @GetMapping
    public Iterable<BuyersPlan> getAllPlans() {
        return buyersPlanService.getAllPlans();
    }

    @GetMapping("/{id}")
    public BuyersPlan getPlanById(@PathVariable Long id) {
        try {
            return buyersPlanService.getPlanById(id);
        } catch (NoSuchElementException e) {
            // Handle the exception gracefully (e.g., return a 404 Not Found response)
            throw new ResourceNotFoundException("Buyers plan with ID " + id + " not found");
        }
    }
    }


