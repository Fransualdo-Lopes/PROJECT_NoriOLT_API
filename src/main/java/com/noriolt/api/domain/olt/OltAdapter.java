package com.noriolt.api.domain.olt;

import com.noriolt.api.entity.Olt;

import java.util.Map;

public interface OltAdapter {

    /**
     * Identificador do fabricante suportado pelo adapter
     */
    OltVendor getVendor();

    /**
     * Testa conectividade básica com a OLT
     */
    boolean testConnection(Olt olt);

    /**
     * Retorna informações básicas do sistema da OLT
     */
    Map<String, String> getSystemInfo(Olt olt);

}
