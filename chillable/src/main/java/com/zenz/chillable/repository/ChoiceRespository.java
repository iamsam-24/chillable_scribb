package com.zenz.chillable.repository;

import com.zenz.chillable.entity.Choice;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface ChoiceRespository extends JpaRepository<Choice, UUID> {
}
