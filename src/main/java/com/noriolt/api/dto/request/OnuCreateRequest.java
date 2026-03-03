package com.noriolt.api.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public class OnuCreateRequest {

    @NotBlank(message = "Serial da ONU é obrigatório")
    private String serial;

    @NotNull(message = "OLT é obrigatória")
    private Long oltId;

    @NotBlank(message = "PON é obrigatório")
    private String pon;

    @NotNull(message = "Posição é obrigatória")
    @Positive(message = "Posição deve ser maior que zero")
    private Integer position;

    // getters e setters
    public String getSerial() {
        return serial;
    }

    public void setSerial(String serial) {
        this.serial = serial;
    }

    public Long getOltId() {
        return oltId;
    }

    public void setOltId(Long oltId) {
        this.oltId = oltId;
    }

    public String getPon() {
        return pon;
    }

    public void setPon(String pon) {
        this.pon = pon;
    }

    public Integer getPosition() {
        return position;
    }

    public void setPosition(Integer position) {
        this.position = position;
    }
}

