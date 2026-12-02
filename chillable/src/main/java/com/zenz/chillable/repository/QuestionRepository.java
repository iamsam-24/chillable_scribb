package com.zenz.chillable.repository;

import com.zenz.chillable.entity.Questions;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface QuestionRepository extends JpaRepository<Questions, UUID> {
}
