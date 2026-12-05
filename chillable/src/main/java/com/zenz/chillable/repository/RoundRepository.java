package com.zenz.chillable.repository;

import com.zenz.chillable.entity.Rounds;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface RoundRepository extends JpaRepository<Rounds, UUID> {


}
