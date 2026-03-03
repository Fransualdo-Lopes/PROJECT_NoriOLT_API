package com.noriolt.api.controller;

import com.noriolt.api.dto.request.OltCreateRequest;
import com.noriolt.api.entity.Olt;
import com.noriolt.api.service.OltService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@Tag(name = "OLT", description = "Gerenciamento de OLTs")
@RestController
@RequestMapping("/olts")
public class OltController {

    private final OltService service;

    public OltController(OltService service) {
        this.service = service;
    }

    @Operation(summary = "Cadastrar nova OLT")
    @PostMapping
    public ResponseEntity<Olt> create(@Valid @RequestBody OltCreateRequest request) {
        Olt olt = service.create(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(olt);
    }

    @Operation(summary = "Listar todas as OLTs")
    @GetMapping
    public List<Olt> list() {
        return service.findAll();
    }

    @Operation(summary = "Buscar OLT por ID")
    @GetMapping("/{id}")
    public Olt findById(@PathVariable Long id) {
        return service.findById(id);
    }

    @Operation(summary = "Remover OLT")
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }

    @Operation(summary = "Testar conectividade com a OLT")
    @GetMapping("/{id}/test-connection")
    public Map<String, Boolean> testConnection(@PathVariable Long id) {
        return Map.of("connected", service.testConnection(id));
    }

    @Operation(summary = "Obter informações do sistema da OLT")
    @GetMapping("/{id}/system-info")
    public Map<String, String> getSystemInfo(@PathVariable Long id) {
        return service.getSystemInfo(id);
    }
}
