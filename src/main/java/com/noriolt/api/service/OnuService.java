package com.noriolt.api.service;

import com.noriolt.api.dto.request.OnuCreateRequest;
import com.noriolt.api.entity.Onu;
import com.noriolt.api.entity.Olt;
import com.noriolt.api.repository.OnuRepository;
import com.noriolt.api.repository.OltRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OnuService {

    private final OnuRepository onuRepository;
    private final OltRepository oltRepository;

    public OnuService(OnuRepository onuRepository,
                      OltRepository oltRepository) {
        this.onuRepository = onuRepository;
        this.oltRepository = oltRepository;
    }

    // ======================
    // CREATE
    // ======================
    public Onu create(OnuCreateRequest request) {

        if (onuRepository.existsBySerial(request.getSerial())) {
            throw new IllegalArgumentException("Já existe ONU com este serial");
        }

        if (onuRepository.existsByOltIdAndPonAndPosition(
                request.getOltId(),
                request.getPon(),
                request.getPosition())) {
            throw new IllegalArgumentException("Já existe ONU nessa posição");
        }

        Olt olt = oltRepository.findById(request.getOltId())
                .orElseThrow(() -> new IllegalArgumentException("OLT não encontrada"));

        Onu onu = new Onu();
        onu.setSerial(request.getSerial());
        onu.setPon(request.getPon());
        onu.setPosition(request.getPosition());
        onu.setOlt(olt);

        return onuRepository.save(onu);
    }

    // ======================
    // READ
    // ======================
    public List<Onu> findByOlt(Long oltId) {
        return onuRepository.findByOltId(oltId);
    }
}
