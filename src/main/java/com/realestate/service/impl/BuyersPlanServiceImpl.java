package com.realestate.service.impl;

import com.realestate.entity.BuyersPlan;
import com.realestate.payload.BuyersPlanDto;
import com.realestate.repository.BuyersPlanRepository;
import com.realestate.service.BuyersPlanService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.NoSuchElementException;
import java.util.Optional;

@Service
public class BuyersPlanServiceImpl implements BuyersPlanService {
    @Autowired
    private ModelMapper modelMapper;

    @Autowired
    private BuyersPlanRepository buyersPlanRepository;
    @Override
    public BuyersPlanDto createPlan(BuyersPlanDto buyersPlanDto) {
       BuyersPlan buyersPlan = mapToEntity(buyersPlanDto);
        BuyersPlan savedPlan = buyersPlanRepository.save(buyersPlan);
        BuyersPlanDto dtos = mapToDto(savedPlan);
        return dtos;
    }

    BuyersPlan mapToEntity(BuyersPlanDto buyersPlanDto) {
        BuyersPlan buyersPlan = modelMapper.map(buyersPlanDto, BuyersPlan.class);
        return buyersPlan;
    }

    BuyersPlanDto mapToDto(BuyersPlan buyersPlan){
        BuyersPlanDto buyersPlanDto = modelMapper.map(buyersPlan, BuyersPlanDto.class);
        return buyersPlanDto;
    }

    @Override
    public Iterable<BuyersPlan> getAllPlans() {

        return buyersPlanRepository.findAll();
    }

    @Override
    public Optional<BuyersPlan> findById(Long id) {
        return buyersPlanRepository.findById(id);
    }


    public BuyersPlan getPlanById(Long id) {
        Optional<BuyersPlan> optionalBuyersPlan = findById(id);
        if (optionalBuyersPlan.isPresent()) {
            return optionalBuyersPlan.get();
        } else {
            throw new NoSuchElementException("Buyer's plan with id " + id + "not found");
        }
    }
}
