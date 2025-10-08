package com.example.my_project.service;


import com.example.my_project.handler.BusinessException;
import com.example.my_project.model.Possition;
import com.example.my_project.repository.PossitionRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@SuppressWarnings("unused")
public class PossitionService {

    // logger reserved for future use
    private Logger logger = LoggerFactory.getLogger(this.getClass());

    @Autowired
    private PossitionRepository possitionRepository;


    public List<Possition> getPossitionList() {
        return possitionRepository.findAll();
    }

    public Possition createNewPossition(Possition possition) {
        Possition po = possitionRepository.findByPossitionCode(possition.getPossitionCode());
        if (po != null) {
            throw new BusinessException("Bản ghi đã tồn tại", 500);
        }
        possitionRepository.save(possition);
        return possition;
    }
}
