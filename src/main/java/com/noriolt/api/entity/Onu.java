package com.noriolt.api.entity;

import com.noriolt.api.domain.onu.OnuStatus;
import com.noriolt.api.domain.onu.OnuVendor;
import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(
    name = "onus",
    uniqueConstraints = {
        @UniqueConstraint(columnNames = {"serial"}),
        @UniqueConstraint(columnNames = {"olt_id", "pon", "position"})
    }
)
public class Onu {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /* ======================
       Relacionamentos
       ====================== */

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "olt_id", nullable = false)
    private Olt olt;

    /* ======================
       Dados da ONU
       ====================== */

    @Column(nullable = false)
    private String serial;

    @Column(nullable = false)
    private String modelo;

    /**
     * Exemplo:
     *  - 0/1/3
     *  - frame/slot/port
     */
    @Column(nullable = false)
    private String pon;

    @Column(nullable = false)
    private Integer position;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private OnuVendor vendor;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private OnuStatus status = OnuStatus.UNKNOWN;

    @Column(nullable = false)
    private boolean ativa = true;

    /* ======================
       Auditoria
       ====================== */

    @Column(name = "criada_em", updatable = false)
    private LocalDateTime criadaEm;

    @PrePersist
    protected void onCreate() {
        this.criadaEm = LocalDateTime.now();
    }

    /* ======================
       Getters and Setters
       ====================== */

    public Long getId() {
        return id;
    }

    public Olt getOlt() {
        return olt;
    }

    public void setOlt(Olt olt) {
        this.olt = olt;
    }

    public String getSerial() {
        return serial;
    }

    public void setSerial(String serial) {
        this.serial = serial;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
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

    public OnuVendor getVendor() {
        return vendor;
    }

    public void setVendor(OnuVendor vendor) {
        this.vendor = vendor;
    }

    public OnuStatus getStatus() {
        return status;
    }

    public void setStatus(OnuStatus status) {
        this.status = status;
    }

    public boolean isAtiva() {
        return ativa;
    }

    public void setAtiva(boolean ativa) {
        this.ativa = ativa;
    }

    public LocalDateTime getCriadaEm() {
        return criadaEm;
    }
}
