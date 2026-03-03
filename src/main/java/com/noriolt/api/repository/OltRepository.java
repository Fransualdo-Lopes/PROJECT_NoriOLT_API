package com.noriolt.api.repository;

import com.noriolt.api.entity.Olt;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface OltRepository extends JpaRepository<Olt, Long> {

    Optional<Olt> findByIp(String ip);

    boolean existsByIp(String ip);
}
