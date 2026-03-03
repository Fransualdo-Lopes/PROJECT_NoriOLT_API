package com.noriolt.api.service;

import com.noriolt.api.domain.olt.OltAdapter;
import com.noriolt.api.domain.olt.OltAdapterFactory;
import com.noriolt.api.dto.request.OltCreateRequest;
import com.noriolt.api.entity.Olt;
import com.noriolt.api.repository.OltRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class OltService {

    private final OltRepository repository;
    private final OltAdapterFactory adapterFactory;

    public OltService(OltRepository repository,
                      OltAdapterFactory adapterFactory) {
        this.repository = repository;
        this.adapterFactory = adapterFactory;
    }

    // ===============================
    // CRUD
    // ===============================

    public Olt create(OltCreateRequest request) {

        if (repository.existsByIp(request.getIp())) {
            throw new IllegalArgumentException("Já existe uma OLT cadastrada com este IP");
        }

        Olt olt = new Olt();
        olt.setFabricante(request.getFabricante());
        olt.setModelo(request.getModelo());
        olt.setIp(request.getIp());
        olt.setLocalizacao(request.getLocalizacao());
        olt.setVendor(request.getVendor());

        return repository.save(olt);
    }

    public List<Olt> findAll() {
        return repository.findAll();
    }

    public Olt findById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("OLT não encontrada"));
    }

    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new IllegalArgumentException("OLT não encontrada");
        }
        repository.deleteById(id);
    }

    // ===============================
    // INTEGRAÇÃO COM OLT (ADAPTER)
    // ===============================

    public boolean testConnection(Long id) {
        Olt olt = findById(id);
        OltAdapter adapter = adapterFactory.getAdapter(olt.getVendor());
        return adapter.testConnection(olt);
    }

    public Map<String, String> getSystemInfo(Long id) {
        Olt olt = findById(id);
        OltAdapter adapter = adapterFactory.getAdapter(olt.getVendor());
        return adapter.getSystemInfo(olt);
    }
}
