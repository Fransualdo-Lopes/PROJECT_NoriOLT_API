package com.noriolt.api.dto.request;

import com.noriolt.api.domain.olt.OltVendor;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class OltCreateRequest {

    @NotBlank(message = "Nome da OLT é obrigatório")
    private String nome;

    @NotBlank(message = "Fabricante é obrigatório")
    private String fabricante;

    @NotBlank(message = "Modelo é obrigatório")
    private String modelo;

    @NotBlank(message = "IP da OLT é obrigatório")
    private String ip;

    @NotBlank(message = "Localização é obrigatória")
    private String localizacao;

    @NotNull(message = "Vendor da OLT é obrigatório")
    private OltVendor vendor;

    // ======================
    // GETTERS / SETTERS
    // ======================

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getFabricante() {
        return fabricante;
    }

    public void setFabricante(String fabricante) {
        this.fabricante = fabricante;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public String getIp() {
        return ip;
    }

    public void setIp(String ip) {
        this.ip = ip;
    }

    public String getLocalizacao() {
        return localizacao;
    }

    public void setLocalizacao(String localizacao) {
        this.localizacao = localizacao;
    }

    public OltVendor getVendor() {
        return vendor;
    }

    public void setVendor(OltVendor vendor) {
        this.vendor = vendor;
    }
}
