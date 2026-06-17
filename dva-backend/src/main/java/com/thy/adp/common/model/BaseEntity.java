package com.thy.adp.common.model;

import lombok.Getter;
import lombok.Setter;

import javax.persistence.*;
import java.sql.Timestamp;

@Getter
@Setter
@MappedSuperclass
public abstract class BaseEntity {

    @Id
    @Column(name = "ID")
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "default_seq")
    private Long id;

    @Column(name = "TENANT_ID")
    private Long tenantId;

    @Column(name = "CRE_DATE")
    private Timestamp creDate;

    @Column(name = "MOD_DATE")
    private Timestamp modDate;

    @Column(name = "CRE_BY")
    private Long creBy;

    @Column(name = "MOD_BY")
    private Long modBy;

    @Column(name = "RECORD_STATUS")
    private Integer recordStatus;

    @PrePersist
    protected void onCreate() {
        creDate = new Timestamp(System.currentTimeMillis());
        modDate = creDate;
        if (recordStatus == null) {
            recordStatus = 1;
        }
    }

    @PreUpdate
    protected void onUpdate() {
        modDate = new Timestamp(System.currentTimeMillis());
    }
}
