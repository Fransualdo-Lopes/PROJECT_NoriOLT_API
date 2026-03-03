package com.noriolt.api.controller;

import com.noriolt.api.dto.request.OnuCreateRequest;
import com.noriolt.api.entity.Onu;
import com.noriolt.api.service.OnuService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "ONU", description = "Gerenciamento de ONUs")
@RestController
@RequestMapping("/onus")
public class OnuController {

    private final OnuService service;

    public OnuController(OnuService service) {
        this.service = service;
    }

    @Operation(summary = "Cadastrar nova ONU")
    @PostMapping
    public Onu create(@Valid @RequestBody OnuCreateRequest request) {
        return service.create(request);
    }

    @Operation(summary = "Listar ONUs por OLT")
    @GetMapping("/olt/{oltId}")
    public List<Onu> listByOlt(@PathVariable Long oltId) {
        return service.findByOlt(oltId);
    }
}
