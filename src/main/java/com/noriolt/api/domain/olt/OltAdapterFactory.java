package com.noriolt.api.domain.olt;

import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class OltAdapterFactory {

    private final List<OltAdapter> adapters;

    public OltAdapterFactory(List<OltAdapter> adapters) {
        this.adapters = adapters;
    }

    public OltAdapter getAdapter(OltVendor vendor) {
        return adapters.stream()
                .filter(adapter -> adapter.getVendor() == vendor)
                .findFirst()
                .orElseThrow(() ->
                        new IllegalArgumentException("Fabricante não suportado: " + vendor));
    }
}
