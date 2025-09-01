//package com.backnd.backnd.entity;
//
//import jakarta.persistence.*;
//
//@Entity
//@Table(name = "PSX_PROFILES")
//public class PSX_PROFILES {
//
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private Integer profile_id;
//
//    @Lob
//    @Column(name = "metatable_csv", columnDefinition = "LONGTEXT") // safer for large CSV
//    private String metatable_csv;
//
//    @Column(name = "scale_stringet_csv", nullable = true) // required
//    private String scale_stringet_csv;
//
//    // --- Constructors ---
//    public PSX_PROFILES() {
//    }
//
//    public PSX_PROFILES(String metatable_csv, String scale_stringet_csv) {
//        this.metatable_csv = metatable_csv;
//        this.scale_stringet_csv = scale_stringet_csv;
//    }
//
//    // --- Getters and Setters ---
//    public Integer getProfile_id() {
//        return profile_id;
//    }
//
//    public void setProfile_id(Integer profile_id) {
//        this.profile_id = profile_id;
//    }
//
//    public String getMetatable_csv() {
//        return metatable_csv;
//    }
//
//    public void setMetatable_csv(String metatable_csv) {
//        this.metatable_csv = metatable_csv;
//    }
//
//    public String getScale_stringet_csv() {
//        return scale_stringet_csv;
//    }
//
//    public void setScale_stringet_csv(String scale_stringet_csv) {
//        this.scale_stringet_csv = scale_stringet_csv;
//    }
//}
package com.backnd.backnd.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "PSX_PROFILES")
public class PSX_PROFILES {

    @Id
    private Long profileId; // from CSV/request, no auto-generation

    @Lob
    @Column(name = "metatable_csv", columnDefinition = "LONGTEXT")
    private String metatableCsv;

    @Column(name = "scale_stringet_csv", columnDefinition = "LONGTEXT")
    private String scaleStringetCsv;

    @Column(name = "lchgtime")
    private String lchgtime;

    @Column(name = "active")
    private Boolean active;

    @Column(name = "approval_ts")
    private String approvalTs;

    @Column(name = "checker")
    private String checker;

    @Column(name = "approved")
    private Boolean approved;

    @Column(name = "isdeletedby")
    private String isDeletedBy;

    @Column(name = "isrelational")
    private Boolean isRelational;

    @Column(name = "maker")
    private String maker;

    @Column(name = "profile_desc")
    private String profileDesc;

    @Column(name = "profile_name")
    private String profileName;

    @Lob
    @Column(name = "ranking_csv", columnDefinition = "LONGTEXT")
    private String rankingCsv;

    @Column(name = "remarks")
    private String remarks;

    @Lob
    @Column(name = "residual_parameters", columnDefinition = "LONGTEXT")
    private String residualParameters;

    @Column(name = "tenant_id")
    private String tenantId;

    @Lob
    @Column(name = "weightages_csv", columnDefinition = "LONGTEXT")
    private String weightagesCsv;

    // getters & setters
    public Long getProfileId() { return profileId; }
    public void setProfileId(Long profileId) { this.profileId = profileId; }

    public String getMetatableCsv() { return metatableCsv; }
    public void setMetatableCsv(String metatableCsv) { this.metatableCsv = metatableCsv; }

    public String getScaleStringetCsv() { return scaleStringetCsv; }
    public void setScaleStringetCsv(String scaleStringetCsv) { this.scaleStringetCsv = scaleStringetCsv; }

    public String getLchgtime() { return lchgtime; }
    public void setLchgtime(String lchgtime) { this.lchgtime = lchgtime; }

    public Boolean getActive() { return active; }
    public void setActive(Boolean active) { this.active = active; }

    public String getApprovalTs() { return approvalTs; }
    public void setApprovalTs(String approvalTs) { this.approvalTs = approvalTs; }

    public String getChecker() { return checker; }
    public void setChecker(String checker) { this.checker = checker; }

    public Boolean getApproved() { return approved; }
    public void setApproved(Boolean approved) { this.approved = approved; }

    public String getIsDeletedBy() { return isDeletedBy; }
    public void setIsDeletedBy(String isDeletedBy) { this.isDeletedBy = isDeletedBy; }

    public Boolean getIsRelational() { return isRelational; }
    public void setIsRelational(Boolean isRelational) { this.isRelational = isRelational; }

    public String getMaker() { return maker; }
    public void setMaker(String maker) { this.maker = maker; }

    public String getProfileDesc() { return profileDesc; }
    public void setProfileDesc(String profileDesc) { this.profileDesc = profileDesc; }

    public String getProfileName() { return profileName; }
    public void setProfileName(String profileName) { this.profileName = profileName; }

    public String getRankingCsv() { return rankingCsv; }
    public void setRankingCsv(String rankingCsv) { this.rankingCsv = rankingCsv; }

    public String getRemarks() { return remarks; }
    public void setRemarks(String remarks) { this.remarks = remarks; }

    public String getResidualParameters() { return residualParameters; }
    public void setResidualParameters(String residualParameters) { this.residualParameters = residualParameters; }

    public String getTenantId() { return tenantId; }
    public void setTenantId(String tenantId) { this.tenantId = tenantId; }

    public String getWeightagesCsv() { return weightagesCsv; }
    public void setWeightagesCsv(String weightagesCsv) { this.weightagesCsv = weightagesCsv; }
}