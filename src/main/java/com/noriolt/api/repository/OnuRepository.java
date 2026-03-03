package com.noriolt.api.repository;

import com.noriolt.api.entity.Onu;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OnuRepository extends JpaRepository<Onu, Long> {

    /**
     * Verifica se já existe ONU com o mesmo serial
     */
    boolean existsBySerial(String serial);

    /**
     * Verifica se já existe ONU na mesma OLT, PON e posição
     */
    boolean existsByOltIdAndPonAndPosition(Long oltId, String pon, Integer position);

    /**
     * Lista ONUs por OLT
     */
    List<Onu> findByOltId(Long oltId);
}

