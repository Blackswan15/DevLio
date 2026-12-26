package com.devlio.devlio.entity;

import java.time.OffsetDateTime;

import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.GenerationType;
@Entity
@Table(name="account_stats")
public class AccountStat {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name="linked_acc_id")
    private Integer linkedAccId;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name="stats_data",columnDefinition = "jsonb")
    private String statsData;

    @Column(name="fetched_at")
    private OffsetDateTime fetchedAt;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Integer getLinkedAccId() {
        return linkedAccId;
    }

    public void setLinkedAccId(Integer linkedAccId) {
        this.linkedAccId = linkedAccId;
    }

    public String getStatsData() {
        return statsData;
    }

    public void setStatsData(String statsData) {
        this.statsData = statsData;
    }

    public OffsetDateTime getFetchedAt() {
        return fetchedAt;
    }

    public void setFetchedAt(OffsetDateTime fetchedAt) {
        this.fetchedAt = fetchedAt;
    }

    
}
