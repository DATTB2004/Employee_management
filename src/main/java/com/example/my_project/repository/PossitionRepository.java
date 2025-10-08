package com.example.my_project.repository;

import com.example.my_project.model.Possition;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PossitionRepository extends JpaRepository<Possition, Long> {
    Possition findByPossitionCode(String code);
}
